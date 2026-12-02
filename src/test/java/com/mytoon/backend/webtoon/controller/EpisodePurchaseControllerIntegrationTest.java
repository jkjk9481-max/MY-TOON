package com.mytoon.backend.webtoon.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.mytoon.backend.security.JwtTokenProvider;
import com.mytoon.backend.user.entity.Role;
import com.mytoon.backend.user.entity.User;
import com.mytoon.backend.user.entity.UserStatus;
import com.mytoon.backend.user.repository.UserRepository;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;

// PREVIEW 회차 잉크 구매 API: 정상 구매 / 재구매 멱등 / 잉크 부족 / 구매 대상 아님 / 비회원 / 존재하지 않는 회차를
// 실제 Postgres로 검증한다.
@SpringBootTest
@AutoConfigureMockMvc
class EpisodePurchaseControllerIntegrationTest {

    private static final String TITLE_PREFIX = "구매테스트-";
    private static final String NICKNAME_PREFIX = "구매테스트유저-";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebtoonRepository webtoonRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @AfterEach
    void cleanUp() {
        // episode_purchases는 user_id/episode_id FK가 ON DELETE CASCADE라 유저·회차 삭제 시 함께 지워진다
        jdbcTemplate.update("DELETE FROM users WHERE nickname LIKE '" + NICKNAME_PREFIX + "%'");
        jdbcTemplate.update(
                "DELETE FROM episodes WHERE webtoon_id IN (SELECT id FROM webtoons WHERE title LIKE '" + TITLE_PREFIX + "%')");
        webtoonRepository.findAll().stream()
                .filter(w -> w.getTitle().startsWith(TITLE_PREFIX))
                .forEach(webtoonRepository::delete);
    }

    private Webtoon newWebtoon() {
        return webtoonRepository.save(Webtoon.builder().title(TITLE_PREFIX + UUID.randomUUID()).authorName("도윤").build());
    }

    private Episode newEpisode(Webtoon webtoon, int number, EpisodeStatus status) {
        return episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(number + "화").status(status).build());
    }

    private User newUser(int inkBalance) {
        return userRepository.save(User.builder()
                .nickname(NICKNAME_PREFIX + UUID.randomUUID())
                .role(Role.USER)
                .status(UserStatus.ACTIVE)
                .inkBalance(inkBalance)
                .build());
    }

    private String authHeader(Long userId) {
        return "Bearer " + jwtTokenProvider.generateAccessToken(userId, Role.USER);
    }

    private ResultActions purchase(Long webtoonId, Long episodeId, String authHeader) throws Exception {
        var request = post("/api/webtoons/" + webtoonId + "/episodes/" + episodeId + "/purchase");
        if (authHeader != null) {
            request = request.header("Authorization", authHeader);
        }
        return mockMvc.perform(request);
    }

    @Test
    @DisplayName("잉크가 충분하면 구매에 성공하고 2개 차감된다")
    void purchase_withEnoughInk_deductsTwoInk() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);
        User user = newUser(4);

        purchase(webtoon.getId(), episode.getId(), authHeader(user.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.inkBalance").value(2));
    }

    @Test
    @DisplayName("이미 구매한 회차를 다시 요청해도 잉크가 추가로 차감되지 않는다")
    void purchase_alreadyPurchased_doesNotDeductAgain() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);
        User user = newUser(4);
        String auth = authHeader(user.getId());

        purchase(webtoon.getId(), episode.getId(), auth).andExpect(status().isOk());

        purchase(webtoon.getId(), episode.getId(), auth)
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.inkBalance").value(2));
    }

    @Test
    @DisplayName("잉크가 부족하면 409")
    void purchase_notEnoughInk_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);
        User user = newUser(1);

        purchase(webtoon.getId(), episode.getId(), authHeader(user.getId()))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PREVIEW가 아닌 회차는 409")
    void purchase_notPreviewEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PUBLIC);
        User user = newUser(4);

        purchase(webtoon.getId(), episode.getId(), authHeader(user.getId()))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("로그인하지 않으면 401")
    void purchase_guest_returns401() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);

        purchase(webtoon.getId(), episode.getId(), null)
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("존재하지 않는 회차는 404")
    void purchase_episodeNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();
        User user = newUser(4);

        purchase(webtoon.getId(), 0L, authHeader(user.getId()))
                .andExpect(status().isNotFound());
    }
}
