package com.mytoon.backend.mission.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mytoon.backend.mission.entity.EpisodeReadHistory;

public interface EpisodeReadHistoryRepository extends JpaRepository<EpisodeReadHistory, Long> {

    boolean existsByUserIdAndEpisodeId(Long userId, Long episodeId);
}
