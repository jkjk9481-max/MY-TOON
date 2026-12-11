package com.mytoon.backend.webtoon.controller.dto;

import jakarta.validation.constraints.NotBlank;

public record CharacterCreateRequest(
        @NotBlank String name,
        @NotBlank String description,
        @NotBlank String feature,
        int firstEpisodeNumber // 이 인물이 처음 등장한 회차 번호 (내부 id가 아님)
) {
}
