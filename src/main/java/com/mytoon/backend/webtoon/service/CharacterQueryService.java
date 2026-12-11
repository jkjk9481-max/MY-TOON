package com.mytoon.backend.webtoon.service;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.webtoon.controller.dto.CharacterCodexResponse;
import com.mytoon.backend.webtoon.entity.StoryCharacter;
import com.mytoon.backend.webtoon.repository.CharacterDiscoveryRepository;
import com.mytoon.backend.webtoon.repository.EpisodeReadHistoryRepository;
import com.mytoon.backend.webtoon.repository.StoryCharacterRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;

import lombok.RequiredArgsConstructor;

// 독자(로그인 회원)용 인물 도감 조회. 자격 없는 인물은 목록에서 완전히 숨기고,
// 자격은 있지만 아직 카드를 안 눌러본 인물은 "???" 상태(이름/설명/특징/첫등장회차 전부 null)로 보여준다.
@Service
@RequiredArgsConstructor
public class CharacterQueryService {

    private final StoryCharacterRepository characterRepository;
    private final WebtoonRepository webtoonRepository;
    private final EpisodeReadHistoryRepository episodeReadHistoryRepository;
    private final CharacterDiscoveryRepository characterDiscoveryRepository;

    public List<CharacterCodexResponse> list(Long webtoonId, Long userId) {
        if (!webtoonRepository.existsById(webtoonId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 작품입니다.");
        }

        return characterRepository.findByWebtoonId(webtoonId).stream()
                .filter(character -> isEligible(character, userId))
                .map(character -> toResponse(character, userId))
                .toList();
    }


    // TODO 1: userId가 character.getFirstEpisode().getId()를 완독했는지(episodeReadHistoryRepository)로
    //         자격 여부를 반환하기. 완독 안 했으면 이 인물은 목록에 아예 안 보여야 한다.
    private boolean isEligible(StoryCharacter character, Long userId) {
       return episodeReadHistoryRepository.existsByUserIdAndEpisodeId(userId , character.getFirstEpisode().getId());
    }

    // TODO 2: characterDiscoveryRepository로 userId가 이 character를 수집했는지 확인해서
    //         - 수집했으면: 모든 필드를 채운 CharacterCodexResponse 반환 (discovered=true)
    //         - 수집 안 했으면: id만 채우고 나머지는 null, firstEpisodeNumber도 null (discovered=false)
    private CharacterCodexResponse toResponse(StoryCharacter character, Long userId) {
        if(characterDiscoveryRepository.existsByUserIdAndCharacterId(userId , character.getId())){
            // DB에 이 유저가 이 인물을 수집한 기록이있는가?를 찾는다 행이있으면 true
            return new CharacterCodexResponse(character.getId(),  character.getName(), character.getDescription(),
                    character.getFeature() , character.getFirstEpisode().getEpisodeNumber() , true);
        }else{
            // 없으면 id만 채우고 나머지는 ????이런식으로 보여준다
            return new CharacterCodexResponse(character.getId() , null , null , null , null , false);
        }


    }
}
