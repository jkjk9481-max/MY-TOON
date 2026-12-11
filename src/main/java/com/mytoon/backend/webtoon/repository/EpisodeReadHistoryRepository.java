package com.mytoon.backend.webtoon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mytoon.backend.webtoon.entity.EpisodeReadHistory;

public interface EpisodeReadHistoryRepository extends JpaRepository<EpisodeReadHistory, Long> {

    boolean existsByUserIdAndEpisodeId(Long userId, Long episodeId);
}
