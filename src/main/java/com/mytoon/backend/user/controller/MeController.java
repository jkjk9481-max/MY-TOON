package com.mytoon.backend.user.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mytoon.backend.user.controller.dto.InkBalanceResponse;
import com.mytoon.backend.user.service.UserQueryService;

import lombok.RequiredArgsConstructor;

// "로그인한 나"의 정보를 묻는 API. URL에 userId를 넣지 않고 JWT 토큰에서 꺼낸 id만 쓴다
// (URL에 id를 넣으면 숫자만 바꿔서 남의 정보를 보는 IDOR 문제가 생길 수 있어서).
// /api/me/**는 SecurityConfig의 anyRequest().authenticated()에 걸리므로 비회원은 여기 오기 전에 401로 막힌다.
@RestController
@RequestMapping("/api/me")
@RequiredArgsConstructor
public class MeController {

    private final UserQueryService userQueryService;

    @GetMapping("/ink")
    public InkBalanceResponse ink(Authentication authentication) {
        // URL에 userId가 없는 이유는 로그인한 유저가 자기 id 대신 남의 id를 넣어서 요청해도 서버가 못 막을수도있다
        Long userId = (Long) authentication.getPrincipal();
        return new InkBalanceResponse(userQueryService.getInkBalance(userId));
    }
}
