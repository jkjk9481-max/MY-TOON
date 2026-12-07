package com.mytoon.backend.webtoon.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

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

// 내 구매 내역 조회 API: 최신순 정렬·필드·지금 무료로 풀린 경우의 표시, 내역 없음, 비회원을 실제 Postgres로 검증한다.
@SpringBootTest
@AutoConfigureMockMvc
class MePurchaseControllerIntegrationTest {

    private static final String TITLE_PREFIX = "구매내역테스트-";
    private static final String NICKNAME_PREFIX = "구매내역테스트유저-";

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

    private User newUser() {
        return userRepository.save(User.builder()
                .nickname(NICKNAME_PREFIX + UUID.randomUUID())
                .role(Role.USER)
                .status(UserStatus.ACTIVE)
                .inkBalance(0)
                .build());
    }

    private String authHeader(Long userId) {
        return "Bearer " + jwtTokenProvider.generateAccessToken(userId, Role.USER);
    }

    // purchasedAt은 @CreationTimestamp라 엔티티 빌더로 직접 못 넣으므로, 정렬 검증용으로 시각을 지정해 직접 INSERT한다.
    private void insertPurchase(Long userId, Long episodeId, Instant purchasedAt) {
        jdbcTemplate.update(
                "INSERT INTO episode_purchases (user_id, episode_id, purchased_at) VALUES (?, ?, ?)",
                userId, episodeId, Timestamp.from(purchasedAt));
    }

    @Test
    @DisplayName("구매 내역 2개는 최신 구매가 먼저 오고 필드가 정확하다")
    void purchases_withTwoPurchases_returnsNewestFirstWithFields() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode older = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);
        Episode newer = newEpisode(webtoon, 2, EpisodeStatus.PREVIEW);
        User user = newUser();

        insertPurchase(user.getId(), older.getId(), Instant.parse("2026-12-01T00:00:00Z"));
        insertPurchase(user.getId(), newer.getId(), Instant.parse("2026-12-05T00:00:00Z"));

        mockMvc.perform(get("/api/me/purchases").header("Authorization", authHeader(user.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].episodeId").value(newer.getId()))
                .andExpect(jsonPath("$[0].webtoonId").value(webtoon.getId()))
                .andExpect(jsonPath("$[0].webtoonTitle").value(webtoon.getTitle()))
                .andExpect(jsonPath("$[0].episodeNumber").value(2))
                .andExpect(jsonPath("$[0].episodeTitle").value("2화"))
                .andExpect(jsonPath("$[0].currentlyPublic").value(false))
                .andExpect(jsonPath("$[1].episodeId").value(older.getId()));
    }

    @Test
    @DisplayName("구매 당시 PREVIEW였다가 지금 PUBLIC으로 풀린 회차는 currentlyPublic이 true")
    void purchases_episodeNowPublic_currentlyPublicTrue() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode episode = newEpisode(webtoon, 1, EpisodeStatus.PREVIEW);
        User user = newUser();
        insertPurchase(user.getId(), episode.getId(), Instant.now());

        episode.updateStatus(EpisodeStatus.PUBLIC);
        episodeRepository.save(episode);

        mockMvc.perform(get("/api/me/purchases").header("Authorization", authHeader(user.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].currentlyPublic").value(true));
    }

    @Test
    @DisplayName("구매 내역이 없으면 빈 배열")
    void purchases_none_returnsEmptyArray() throws Exception {
        User user = newUser();

        mockMvc.perform(get("/api/me/purchases").header("Authorization", authHeader(user.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    @DisplayName("존재하지 않는 userId로 요청했을때 200 + [] == oK")
    void purchases_none_returnsEmptyUser() throws Exception{
        mockMvc.perform(get("/api/me/purchases").header("Authorization", authHeader(Long.MAX_VALUE)))
                .andExpect(status().isOk());
        // 실제 서버를 띄우지않고 , 서버에 요청을 보내면 어떻게 반응하는지 가짜로 테스트해보는 도구
        // url을 요청하면 -> 이 요청에 로그인 토큰을 하나 붙이는데 그 토큰은 Long.MAX_VALUE( 자바에서 표현 가능한 가장 큰 숫자 , 실제로 존재할리 없는 userId)
        // -> 가진 가짜 유저인척하는 토큰 -> 위 요청을 보냈을때 돌아온 응답이 200이어야한다
    }

    @Test
    @DisplayName("로그인하지 않으면 401")
    void purchases_guest_returns401() throws Exception {
        mockMvc.perform(get("/api/me/purchases"))
                .andExpect(status().isUnauthorized());
    }
}
