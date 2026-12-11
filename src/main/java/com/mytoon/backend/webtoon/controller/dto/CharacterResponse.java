package com.mytoon.backend.webtoon.controller.dto;

import java.time.Instant;

import com.mytoon.backend.webtoon.entity.StoryCharacter;

// 관리자용 응답 - 항상 전체 정보
public record CharacterResponse(
        Long id,
        Long webtoonId,
        String name,
        String description,
        String feature,
        int firstEpisodeNumber,
        Instant createdAt
) {
    public static CharacterResponse from(StoryCharacter character) {
        return new CharacterResponse(
                character.getId(),
                character.getWebtoon().getId(),
                character.getName(),
                character.getDescription(),
                character.getFeature(),
                character.getFirstEpisode().getEpisodeNumber(),
                character.getCreatedAt()
        );
    }
}
