package com.mytoon.backend.webtoon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mytoon.backend.webtoon.entity.CharacterDiscovery;

public interface CharacterDiscoveryRepository extends JpaRepository<CharacterDiscovery, Long> {

    boolean existsByUserIdAndCharacterId(Long userId, Long characterId);
}
