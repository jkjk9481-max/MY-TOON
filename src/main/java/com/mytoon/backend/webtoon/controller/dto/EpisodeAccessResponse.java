package com.mytoon.backend.webtoon.controller.dto;

public record EpisodeAccessResponse(
        Long id, // 구매/완독/이미지 조회 API가 받는 실제 DB id (episodeNumber와는 다름)
        int episodeNumber,
        String title,
        boolean accessible, // 이 회차를 지금 이 사용자가 실제로 읽을 수 있는지
        String reason, // accessible이 true면 null, false면 "LOGIN_REQUIRED" 또는 "INK_REQUIRED"
        boolean releasingTomorrow // PREVIEW 회차가 내일 무료로 풀리는 경우만 true (그 외엔 항상 false)
) {
}
