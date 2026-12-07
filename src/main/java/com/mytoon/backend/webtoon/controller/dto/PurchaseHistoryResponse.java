package com.mytoon.backend.webtoon.controller.dto;

import java.time.Instant;

public record PurchaseHistoryResponse(
        Long webtoonId,
        String webtoonTitle,
        Long episodeId,
        int episodeNumber,
        String episodeTitle,
        Instant purchasedAt,
        boolean currentlyPublic // 구매 당시엔 PREVIEW였지만 지금은 무료(PUBLIC)로 풀렸으면 true
) {
}
