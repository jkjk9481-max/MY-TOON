package com.mytoon.backend.user.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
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

import com.mytoon.backend.security.JwtTokenProvider;
import com.mytoon.backend.user.entity.Role;
import com.mytoon.backend.user.entity.User;
import com.mytoon.backend.user.entity.UserStatus;
import com.mytoon.backend.user.repository.UserRepository;

// 내 잉크 잔액 조회 API: 정상 조회 / 비회원 401 / 토큰은 유효한데 회원이 없음 404를 실제 Postgres로 검증한다.
@SpringBootTest
@AutoConfigureMockMvc
class MeControllerIntegrationTest {

    private static final String NICKNAME_PREFIX = "내정보테스트유저-";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @AfterEach
    void cleanUp() {
        jdbcTemplate.update("DELETE FROM users WHERE nickname LIKE '" + NICKNAME_PREFIX + "%'");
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

    @Test
    @DisplayName("로그인 회원은 자기 잉크 잔액을 받는다")
    void ink_loggedIn_returnsBalance() throws Exception {
        User user = newUser(4);

        mockMvc.perform(get("/api/me/ink").header("Authorization", authHeader(user.getId())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.inkBalance").value(4));
    }

    @Test
    @DisplayName("로그인하지 않으면 401")
    void ink_guest_returns401() throws Exception {
        mockMvc.perform(get("/api/me/ink"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @DisplayName("토큰은 유효하지만 DB에 없는 회원이면 404")
    void ink_userNotFound_returns404() throws Exception {
        mockMvc.perform(get("/api/me/ink").header("Authorization", authHeader(Long.MAX_VALUE)))
                .andExpect(status().isNotFound());
    }
}
