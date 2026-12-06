package com.mytoon.backend.webtoon.controller.dto;

import java.time.Instant;
import java.time.LocalDate;

import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;

public record EpisodeResponse(
        Long id,
        Long webtoonId,
        int episodeNumber,
        String title,
        EpisodeStatus status,
        Instant createdAt,
        LocalDate freeReleaseAt // PREVIEW를 거친 적 없으면 null
) {
    public static EpisodeResponse from(Episode episode) {
        return new EpisodeResponse(
                episode.getId(),
                episode.getWebtoon().getId(),
                episode.getEpisodeNumber(),
                episode.getTitle(),
                episode.getStatus(),
                episode.getCreatedAt(),
                episode.getFreeReleaseAt()
        );
    }
}
