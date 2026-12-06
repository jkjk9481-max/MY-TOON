package com.mytoon.backend.webtoon.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;

import lombok.RequiredArgsConstructor;

// 예약일(free_release_at)이 지난 PREVIEW 회차를 주기적으로 찾아 자동으로 PUBLIC 전환한다.
@Component
@RequiredArgsConstructor
public class EpisodeReleaseScheduler {

    private final EpisodeRepository episodeRepository;
    private final EpisodeService episodeService;

    @Transactional
    @Scheduled(fixedRate = 10 * 60 * 1000) // 10분마다
    public void releaseDueEpisodes() {
        List<Episode> dueEpisodes =
                episodeRepository.findByStatusAndFreeReleaseAtLessThanEqual(EpisodeStatus.PREVIEW, LocalDate.now());

        for (Episode episode : dueEpisodes) {
            episodeService.updateStatus(episode.getWebtoon().getId(), episode.getId(), EpisodeStatus.PUBLIC);
        }
    }
}
