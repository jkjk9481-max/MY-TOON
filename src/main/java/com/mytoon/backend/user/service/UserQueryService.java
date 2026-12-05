package com.mytoon.backend.user.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

// 회원 정보 조회 전용 (AuthService는 로그인/토큰 담당이라 분리)
@Service
@RequiredArgsConstructor
public class UserQueryService {

    private final UserRepository userRepository;

    public int getInkBalance(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND , "존재하지않는 회원입니다"))
                .getInkBalance();
    }
}
