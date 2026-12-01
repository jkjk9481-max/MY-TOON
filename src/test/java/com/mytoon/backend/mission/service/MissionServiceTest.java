package com.mytoon.backend.mission.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mytoon.backend.user.entity.Role;
import com.mytoon.backend.user.entity.User;
import com.mytoon.backend.user.entity.UserStatus;
import com.mytoon.backend.user.repository.UserRepository;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;
import org.springframework.web.server.ResponseStatusException;

// 완독 미션(연속 3일 성공 -> 잉크 보상)이 실제 Postgres에서 의도대로 동작하는지 확인한다.
@SpringBootTest
class MissionServiceTest {

    private static final String PREFIX = "미션테스트-";

    @Autowired
    private MissionService missionService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WebtoonRepository webtoonRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private Webtoon webtoon;

    @BeforeEach
    void setUp() {
        webtoon = webtoonRepository.save(Webtoon.builder().title(PREFIX + UUID.randomUUID()).authorName("도윤").build());
        // 테스트 실행하기전에 테스트용 작품 하나 새로 만든다 UUID를 붙이는 이유는 title에 UNIQUE 제약이있어서
        // 테스트를 여러 번 돌려도 제목이 겹치지않게 하기위함
    }

    @AfterEach
    void cleanUp() {
        // users 삭제 시 episode_read_history는 ON DELETE CASCADE로 같이 지워짐
        jdbcTemplate.update("DELETE FROM users WHERE nickname LIKE '" + PREFIX + "%'");
        jdbcTemplate.update("DELETE FROM episodes WHERE webtoon_id IN (SELECT id FROM webtoons WHERE title LIKE '" + PREFIX + "%')");
        jdbcTemplate.update("DELETE FROM webtoons WHERE title LIKE '" + PREFIX + "%'");
        // 테스트가 끝나면 만든 데이터를 지운다 다만 순서가 users -> episodes -> webtoons이다
        // 회차가 남아있으면 작품을 못 지우기 떄문에 회차부터 지워야함
    }

    private User newUser() {
        return userRepository.save(User.builder()
                .nickname(PREFIX + UUID.randomUUID())
                .role(Role.USER)
                .status(UserStatus.ACTIVE)
                .build());
        // 회원을 하나 만드는 세팅
    }

    private Episode newEpisode(int number, String title) {
        return episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(title).status(EpisodeStatus.PUBLIC).build());
    }

    @Test
    @DisplayName("3일 연속 완독에 성공하면 잉크 2개를 받고 스트릭이 0으로 리셋된다")
    void applyMissionProgress_thirdConsecutiveDay_grantsInkAndResetsStreak() {
        // completeEpisode()는 내부에서 실제 LocalDate.now()를 쓰기 때문에, 오늘이 매달 1일이면
        // "어제"가 항상 다른 달이 되어버려 테스트가 실행 날짜에 좌우된다. 날짜를 직접 지정해 검증한다.
        User user = newUser();
        user.recordMissionDay(2, LocalDate.of(2026, 6, 14)); // 같은 달 안에서 이틀 전 2일 연속 성공한 상태

        missionService.applyMissionProgress(user, LocalDate.of(2026, 6, 15));

        assertThat(user.getInkBalance()).isEqualTo(2);
        assertThat(user.getMissionStreakDays()).isEqualTo(0);
        assertThat(user.getLastClaimedMonth()).isEqualTo("2026-06");
    }

    @Test
    @DisplayName("이미 완독한 회차를 다시 완독 요청해도 streak·ink는 바뀌지 않는다")
    void completeEpisode_sameEpisodeTwice_doesNotChangeProgress() {
        User user = newUser();
        Episode episode = newEpisode(1, "1화");

        missionService.completeEpisode(user.getId(), webtoon.getId(), episode.getId());
        User afterFirst = userRepository.findById(user.getId()).orElseThrow();
        int streakAfterFirst = afterFirst.getMissionStreakDays();
        int inkAfterFirst = afterFirst.getInkBalance();

        missionService.completeEpisode(user.getId(), webtoon.getId(), episode.getId());
        User afterSecond = userRepository.findById(user.getId()).orElseThrow();

        assertThat(afterSecond.getMissionStreakDays()).isEqualTo(streakAfterFirst);
        assertThat(afterSecond.getInkBalance()).isEqualTo(inkAfterFirst);
    }

    @Test
    @DisplayName("같은 날 다른 회차를 두 번째로 완독해도 스트릭이 깨지지 않는다 (자체 발견했던 버그 재발 방지)")
    void completeEpisode_secondDifferentEpisodeSameDay_keepsStreak() {
        User user = newUser();
        Episode episode1 = newEpisode(1, "1화");
        Episode episode2 = newEpisode(2, "2화");

        missionService.completeEpisode(user.getId(), webtoon.getId(), episode1.getId());
        User afterFirst = userRepository.findById(user.getId()).orElseThrow();
        int streakAfterFirst = afterFirst.getMissionStreakDays();

        missionService.completeEpisode(user.getId(), webtoon.getId(), episode2.getId());
        User afterSecond = userRepository.findById(user.getId()).orElseThrow();

        assertThat(afterSecond.getMissionStreakDays()).isEqualTo(streakAfterFirst);
    }

    @Test
    @DisplayName("이번 달에 이미 보상을 받았으면 다시 3일을 채워도 잉크가 추가 지급되지 않는다")
    void applyMissionProgress_alreadyClaimedThisMonth_doesNotGrantInkAgain() {
        User user = newUser();
        user.addInk(2);
        user.recordMissionDay(2, LocalDate.of(2026, 6, 14));
        user.markMonthClaimed("2026-06");

        missionService.applyMissionProgress(user, LocalDate.of(2026, 6, 15));

        assertThat(user.getInkBalance()).isEqualTo(2); // 늘어나지 않아야 함
    }

    @Test
    @DisplayName("마지막 성공일이 어제여도 달이 바뀌었으면 스트릭이 1로 리셋된다")
    void nextStreak_sameDayGapButDifferentMonth_resetsToOne() {
        // nextStreak()를 직접 호출 - completeEpisode()는 내부에서 LocalDate.now()를 쓰기 때문에
        // "어제인데 달이 다름"이라는 상황을 실제 날짜로는 항상 재현할 수 없어서, 날짜를 직접 지정해 검증한다.
        int result = missionService.nextStreak(2, LocalDate.of(2026, 11, 30), LocalDate.of(2026, 12, 1));

        assertThat(result).isEqualTo(1);
    }

    @Test
    @DisplayName("존재하지 않는 회차로 완독 요청하면 404가 발생한다")
    void completeEpisode_episodeNotFound_throws404() {
        User user = newUser();
        Long notExistingEpisodeId = 0L;
        // 테스트용 회원을 하나 실제로 DB에 만들고 , 절대 존재할수 없는 회차 ID로 0L를 씀

        // TODO(도윤): 여기를 직접 작성하세요.
        assertThatThrownBy(() -> missionService.completeEpisode(user.getId() , webtoon.getId() , notExistingEpisodeId))
        .isInstanceOf(ResponseStatusException.class).extracting("statusCode").isEqualTo(HttpStatus.NOT_FOUND);
        // assertThatThrownBy(() -> missionService.completeEpisode(user.getId() , webtoon.getId() , notExistingEpisodeId))
        // -> AssertJ가 제공하는 "이 코드를 실행하면 예외가 터져야한다"를 검증하는 문법 , 괄호 안이 람다인 이유는 메서드를 지금 바로 호출하는것이아니라
        // 실행할 코드를 감싸서 넘기는것이기 떄문에

        // 최종적으로는 존재하지않는 회차 ID로 완독 요청을하면 , 예외가 터지고 그 상태코드가 404이여야한다
    }
}
