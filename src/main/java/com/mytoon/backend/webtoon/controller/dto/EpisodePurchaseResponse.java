package com.mytoon.backend.webtoon.controller.dto;

public record EpisodePurchaseResponse(
        int inkBalance // 구매 처리 후(이미 구매했던 경우엔 변동 없이) 남은 잉크 잔액
) {
}
