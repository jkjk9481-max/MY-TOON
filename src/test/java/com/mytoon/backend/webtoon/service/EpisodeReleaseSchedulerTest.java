package com.mytoon.backend.webtoon.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeImage;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeImageRepository;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;

// 예약일이 지난 PREVIEW 회차를 스케줄러가 실제로 PUBLIC 전환하는지 실제 Postgres로 검증한다.
@SpringBootTest
class EpisodeReleaseSchedulerTest {

    private static final String PREFIX = "예약공개테스트-";

    @Autowired
    private EpisodeReleaseScheduler scheduler;

    @Autowired
    private WebtoonRepository webtoonRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private EpisodeImageRepository episodeImageRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @AfterEach
    void cleanUp() {
        jdbcTemplate.update(
                "DELETE FROM episodes WHERE webtoon_id IN (SELECT id FROM webtoons WHERE title LIKE '" + PREFIX + "%')");
        webtoonRepository.findAll().stream()
                .filter(w -> w.getTitle().startsWith(PREFIX))
                .forEach(webtoonRepository::delete);
    }

    private Webtoon newWebtoon() {
        return webtoonRepository.save(Webtoon.builder().title(PREFIX + UUID.randomUUID()).authorName("도윤").build());
    }

    private Episode newPreviewEpisode(Webtoon webtoon, int number, LocalDate freeReleaseAt) {
        Episode episode = episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(PREFIX + number + "화").status(EpisodeStatus.PREVIEW)
                .freeReleaseAt(freeReleaseAt).build());
        episodeImageRepository.save(EpisodeImage.builder().episode(episode).order(1).path("cut1").build());
        return episode;
    }

    @Test
    @DisplayName("예약일이 지난 PREVIEW 회차는 PUBLIC으로 전환된다")
    void releaseDueEpisodes_pastDate_becomesPublic() {
        Webtoon webtoon = newWebtoon();
        Episode due = newPreviewEpisode(webtoon, 1, LocalDate.now().minusDays(1));

        scheduler.releaseDueEpisodes();

        Episode reloaded = episodeRepository.findById(due.getId()).orElseThrow();
        assertThat(reloaded.getStatus()).isEqualTo(EpisodeStatus.PUBLIC);
    }

    @Test
    @DisplayName("예약일이 바로 오늘인 PREVIEW 회차도 PUBLIC으로 전환된다")
    void releaseDueEpisodes_today_becomesPublic() {
        Webtoon webtoon = newWebtoon();
        Episode due = newPreviewEpisode(webtoon, 1, LocalDate.now());

        scheduler.releaseDueEpisodes();

        Episode reloaded = episodeRepository.findById(due.getId()).orElseThrow();
        assertThat(reloaded.getStatus()).isEqualTo(EpisodeStatus.PUBLIC);
    }

    @Test
    @DisplayName("예약일이 아직 안 된 PREVIEW 회차는 그대로 둔다")
    void releaseDueEpisodes_futureDate_staysPreview() {
        Webtoon webtoon = newWebtoon();
        Episode notYet = newPreviewEpisode(webtoon, 1, LocalDate.now().plusDays(1));

        scheduler.releaseDueEpisodes();

        Episode reloaded = episodeRepository.findById(notYet.getId()).orElseThrow();
        assertThat(reloaded.getStatus()).isEqualTo(EpisodeStatus.PREVIEW);
    }
}
