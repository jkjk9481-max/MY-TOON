package com.mytoon.backend.webtoon.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mytoon.backend.webtoon.entity.StoryCharacter;

public interface StoryCharacterRepository extends JpaRepository<StoryCharacter, Long> {

    List<StoryCharacter> findByWebtoonId(Long webtoonId);

    Optional<StoryCharacter> findByIdAndWebtoonId(Long id, Long webtoonId);
}
