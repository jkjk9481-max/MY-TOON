package com.mytoon.backend.webtoon.controller.dto;

// 독자용 도감 목록 응답. discovered가 false면 name/description/feature/firstEpisodeNumber는
// 전부 null로 가려진다("???" 상태) - 자격이 없는 인물은 이 목록에 아예 포함되지 않음
public record CharacterCodexResponse(
        Long id,
        String name,
        String description,
        String feature,
        Integer firstEpisodeNumber,
        boolean discovered
) {
}
