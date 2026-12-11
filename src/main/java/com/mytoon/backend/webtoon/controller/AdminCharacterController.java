package com.mytoon.backend.webtoon.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.mytoon.backend.webtoon.controller.dto.CharacterCreateRequest;
import com.mytoon.backend.webtoon.controller.dto.CharacterResponse;
import com.mytoon.backend.webtoon.entity.StoryCharacter;
import com.mytoon.backend.webtoon.service.CharacterService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admin/webtoons/{webtoonId}/characters")
@RequiredArgsConstructor
public class AdminCharacterController {

    private final CharacterService characterService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CharacterResponse create(@PathVariable Long webtoonId, @Valid @RequestBody CharacterCreateRequest request) {
        StoryCharacter character = characterService.create(webtoonId, request);
        return CharacterResponse.from(character);
    }
}
