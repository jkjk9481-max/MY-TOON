package com.mytoon.backend.user.controller.dto;

public record InkBalanceResponse(
        int inkBalance // 로그인한 회원의 현재 잉크 잔액
) {
}
