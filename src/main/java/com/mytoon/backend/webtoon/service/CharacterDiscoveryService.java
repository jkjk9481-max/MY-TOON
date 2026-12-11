package com.mytoon.backend.webtoon.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.user.repository.UserRepository;
import com.mytoon.backend.webtoon.entity.CharacterDiscovery;
import com.mytoon.backend.webtoon.entity.StoryCharacter;
import com.mytoon.backend.webtoon.repository.CharacterDiscoveryRepository;
import com.mytoon.backend.webtoon.repository.EpisodeReadHistoryRepository;
import com.mytoon.backend.webtoon.repository.StoryCharacterRepository;

import lombok.RequiredArgsConstructor;

// 도감에서 인물 카드를 직접 열어 "수집"하는 액션. 자격 없는 인물/존재하지 않는 인물은
// 구분 없이 404(존재 자체를 숨김 - DRAFT 회차와 같은 이유). 이미 수집한 인물은 조용히 성공 처리(멱등).
@Service
@RequiredArgsConstructor
public class CharacterDiscoveryService {

    private final StoryCharacterRepository characterRepository;
    private final CharacterDiscoveryRepository characterDiscoveryRepository;
    private final EpisodeReadHistoryRepository episodeReadHistoryRepository;
    private final UserRepository userRepository;

    @Transactional
    public void collect(Long userId, Long webtoonId, Long characterId) {
        StoryCharacter character = characterRepository.findByIdAndWebtoonId(characterId, webtoonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 인물입니다."));

        boolean eligible = episodeReadHistoryRepository.existsByUserIdAndEpisodeId(userId, character.getFirstEpisode().getId());
        if (!eligible) {
            // 자격이 없어도 "존재하지 않는 인물"과 똑같이 404 - 아직 공개 안 된 인물의 존재를 알려주지 않기 위함
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 인물입니다.");
        }

        if (characterDiscoveryRepository.existsByUserIdAndCharacterId(userId, characterId)) {
            return; // 이미 수집함 - 중복 요청에도 조용히 성공 처리
        }

        try {
            characterDiscoveryRepository.save(
                    CharacterDiscovery.builder()
                            .user(userRepository.findById(userId).orElseThrow())
                            .character(character)
                            .build());
        } catch (DataIntegrityViolationException e) {
            // 거의 동시에 들어온 다른 요청이 먼저 수집을 끝낸 경우 - 이미 성립된 수집이므로 에러 없이 끝낸다
        }
    }
}
