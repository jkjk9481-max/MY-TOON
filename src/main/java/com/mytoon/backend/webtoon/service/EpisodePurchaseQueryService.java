package com.mytoon.backend.webtoon.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mytoon.backend.webtoon.controller.dto.PurchaseHistoryResponse;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodePurchase;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodePurchaseRepository;

import lombok.RequiredArgsConstructor;

// 구매 내역 조회 전용 (구매 처리 자체는 EpisodePurchaseService가 담당 - 쓰기/읽기 분리)
@Service
@RequiredArgsConstructor
public class EpisodePurchaseQueryService {

    private final EpisodePurchaseRepository episodePurchaseRepository;

    public List<PurchaseHistoryResponse> getPurchaseHistory(Long userId) {
        return episodePurchaseRepository.findByUserIdWithEpisodeAndWebtoon(userId).stream()
                .map(this::toResponse)
                .toList();
    }

    private PurchaseHistoryResponse toResponse(EpisodePurchase purchase) {
        Episode episode = purchase.getEpisode();
        Webtoon webtoon = episode.getWebtoon();
        return new PurchaseHistoryResponse(
                webtoon.getId(),
                webtoon.getTitle(),
                episode.getId(),
                episode.getEpisodeNumber(),
                episode.getTitle(),
                purchase.getPurchasedAt(),
                episode.getStatus() == EpisodeStatus.PUBLIC
        );
    }
}
