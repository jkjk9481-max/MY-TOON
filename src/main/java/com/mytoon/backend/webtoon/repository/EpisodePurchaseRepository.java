package com.mytoon.backend.webtoon.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.mytoon.backend.webtoon.entity.EpisodePurchase;

public interface EpisodePurchaseRepository extends JpaRepository<EpisodePurchase, Long> {

    boolean existsByUserIdAndEpisodeId(Long userId, Long episodeId);

    // episode/webtoon을 JOIN FETCH로 같이 가져와서 N+1(구매 개수만큼 회차/작품을 따로 조회하는 문제)을 피한다.
    // 최신 구매가 먼저 오도록 purchasedAt 기준 내림차순(DESC) 정렬.
    @Query("SELECT p FROM EpisodePurchase p " +
            "JOIN FETCH p.episode e " +
            "JOIN FETCH e.webtoon " +
            "WHERE p.user.id = :userId " +
            "ORDER BY p.purchasedAt DESC")
    List<EpisodePurchase> findByUserIdWithEpisodeAndWebtoon(@Param("userId") Long userId);
}
