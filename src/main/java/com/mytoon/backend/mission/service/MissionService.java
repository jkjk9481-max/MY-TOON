package com.mytoon.backend.mission.service;

import java.time.LocalDate;
import java.time.YearMonth;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.user.entity.User;
import com.mytoon.backend.user.repository.UserRepository;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeReadHistory;
import com.mytoon.backend.webtoon.repository.EpisodeReadHistoryRepository;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;

import lombok.RequiredArgsConstructor;

// 완독 미션: 하루에 안 읽은 회차 하나를 끝까지 읽으면 그날 미션 성공, 3일 연속 성공하면
// 잉크 2개 보상 (단, 한 달에 한 번만 - 매달 1일에 자동으로 다시 받을 수 있게 됨)
@Service
@RequiredArgsConstructor
public class MissionService {

    private static final int STREAK_TARGET = 3;
    private static final int REWARD_INK = 2;

    private final UserRepository userRepository;
    private final EpisodeRepository episodeRepository;
    private final EpisodeReadHistoryRepository episodeReadHistoryRepository;

    @Transactional
    public void completeEpisode(Long userId, Long webtoonId, Long episodeId) {
        Episode episode = episodeRepository.findByIdAndWebtoonId(episodeId, webtoonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 회차입니다."));

        // UNIQUE == 똑같은 값 못들어오게 제한 걸어놈
        // 이 if문은 DB에러(500)로 요청이 실패하는 걸 막아줌
        // 같은 회차 재독이 미션에 다시 반영되는걸 막아줌 ( 안 읽은 회차만 인정 )
        if (episodeReadHistoryRepository.existsByUserIdAndEpisodeId(userId, episodeId)) {
            return; // 이미 완독했던 회차 - 다시 읽어도 미션에는 반영 안 함
        }

        User user = userRepository.getReferenceById(userId);
        episodeReadHistoryRepository.save(EpisodeReadHistory.builder()
                .user(user).episode(episode).build());

        applyMissionProgress(user, LocalDate.now());
    }

    // package-private: nextStreak()와 같은 이유 - completeEpisode()를 거치면 LocalDate.now()에
    // 묶여서 날짜 관련 테스트가 실행일에 좌우되므로, 테스트에서 날짜를 직접 지정할 수 있게 열어둠
    void applyMissionProgress(User user, LocalDate today) {
        int streak = nextStreak(user.getMissionStreakDays(), user.getLastMissionDate(), today);
        user.recordMissionDay(streak, today);

        if (streak < STREAK_TARGET) {
            return;
        }

        String thisMonth = YearMonth.from(today).toString();
        if (!thisMonth.equals(user.getLastClaimedMonth())) {
            user.addInk(REWARD_INK);
            user.markMonthClaimed(thisMonth);
        }
        user.recordMissionDay(0, today); // 3일을 채웠으니(보상 여부와 무관하게) 다음 3일을 새로 센다
    }

    // 오늘 이미 성공 처리됐으면 그대로, "어제 + 이번 달과 같은 달"이면 이어서 연속,
    // 그 외(건너뛰었거나 달이 바뀜)엔 오늘부터 다시 1일째 - 달이 바뀌면 스트릭이 끊긴다
    // package-private: 월 경계 테스트가 실제 날짜에 좌우되지 않도록 날짜를 직접 지정해서 단위 테스트하기 위함
    int nextStreak(int currentStreak, LocalDate lastMissionDate, LocalDate today) {
        if (lastMissionDate == null) {
            return 1; // 1.생애 첫 미션 성공
        }
        if (lastMissionDate.equals(today)) {
            return currentStreak; // 2.오늘 이미 성공 처리됨 - 그대로 유지
        }
        boolean isYesterday = lastMissionDate.equals(today.minusDays(1));
        boolean isSameMonth = YearMonth.from(lastMissionDate).equals(YearMonth.from(today));
        if (isYesterday && isSameMonth) {
            return currentStreak + 1; // 3.어제성공 + 같은달 -> 연속 + 1
        }
        return 1; // 그 외(건너뜀 또는 달이 바뀜) -> 1로 리셋
    }
}
