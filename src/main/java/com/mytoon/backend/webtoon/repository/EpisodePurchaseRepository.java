package com.mytoon.backend.webtoon.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mytoon.backend.webtoon.entity.EpisodePurchase;

public interface EpisodePurchaseRepository extends JpaRepository<EpisodePurchase, Long> {

    boolean existsByUserIdAndEpisodeId(Long userId, Long episodeId);
}
