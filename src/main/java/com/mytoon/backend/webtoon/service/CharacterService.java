package com.mytoon.backend.webtoon.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.webtoon.controller.dto.CharacterCreateRequest;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.StoryCharacter;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.StoryCharacterRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CharacterService {

    private final StoryCharacterRepository characterRepository;
    private final WebtoonRepository webtoonRepository;
    private final EpisodeRepository episodeRepository;

    @Transactional
    public StoryCharacter create(Long webtoonId, CharacterCreateRequest request) {
        Webtoon webtoon = webtoonRepository.findById(webtoonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 작품입니다."));

        Episode firstEpisode = episodeRepository.findByWebtoonIdAndEpisodeNumber(webtoonId, request.firstEpisodeNumber())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 회차입니다."));

        return characterRepository.save(
                StoryCharacter.builder()
                        .webtoon(webtoon)
                        .name(request.name().trim())
                        .description(request.description().trim())
                        .feature(request.feature().trim())
                        .firstEpisode(firstEpisode)
                        .build()
        );
    }
}
