package com.mytoon.backend.webtoon.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.multipart;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.test.web.servlet.request.MockMultipartHttpServletRequestBuilder;

import com.mytoon.backend.security.JwtTokenProvider;
import com.mytoon.backend.user.entity.Role;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeImageRepository;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;
import com.mytoon.backend.webtoon.service.EpisodeImageStorage;

// 실제 Postgres + 실제 디스크 I/O로 이미지 업로드(전체 교체) 흐름을 검증한다.
// DRAFT만 업로드 가능(409), 파일 유효성(400), 전체 교체(재업로드) 동작을 실제로 확인한다.
@SpringBootTest
@AutoConfigureMockMvc
class AdminEpisodeImageControllerIntegrationTest {

    private static final String TITLE_PREFIX = "테스트작품-";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebtoonRepository webtoonRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private EpisodeImageRepository episodeImageRepository;

    @Autowired
    private EpisodeImageStorage episodeImageStorage;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // 테스트에서 실제로 디스크에 쓴 회차 디렉토리를 기억해뒀다가, 끝나면 직접 지운다
    // (DB는 ON DELETE CASCADE로 정리되지만 파일은 누가 지워주지 않음)
    private final List<long[]> createdEpisodeDirs = new ArrayList<>();

    @AfterEach
    void cleanUp() {
        jdbcTemplate.update(
                "DELETE FROM episodes WHERE webtoon_id IN (SELECT id FROM webtoons WHERE title LIKE '" + TITLE_PREFIX + "%')");
        webtoonRepository.findAll().stream()
                .filter(w -> w.getTitle().startsWith(TITLE_PREFIX))
                .forEach(webtoonRepository::delete);
        createdEpisodeDirs.forEach(ids -> episodeImageStorage.deleteEpisodeDir(ids[0], ids[1]));
    }

    private String adminAuthHeader() {
        return "Bearer " + jwtTokenProvider.generateAccessToken(1L, Role.ADMIN);
    }

    private Webtoon newWebtoon() {
        return webtoonRepository.save(Webtoon.builder().title(TITLE_PREFIX + UUID.randomUUID()).authorName("도윤").build());
    }

    private Episode newEpisode(Webtoon webtoon, int number, String title, EpisodeStatus status) {
        Episode episode = episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(title).status(status).build());
        createdEpisodeDirs.add(new long[] {webtoon.getId(), episode.getId()});
        return episode;
    }

    private MockMultipartFile image(String fileName, String contentType, byte[] content) {
        return new MockMultipartFile("files", fileName, contentType, content);
    }

    private ResultActions upload(Long webtoonId, Long episodeId, List<MockMultipartFile> files) throws Exception {
        MockMultipartHttpServletRequestBuilder request =
                multipart("/api/admin/webtoons/" + webtoonId + "/episodes/" + episodeId + "/images");
        files.forEach(request::file);
        return mockMvc.perform(request.header("Authorization", adminAuthHeader()));
    }

    @Test
    @DisplayName("DRAFT 회차에 이미지 2장을 업로드하면 200과 순서대로 응답한다")
    void upload_success_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);

        upload(webtoon.getId(), ep.getId(), List.of(
                image("a.jpg", "image/jpeg", new byte[] {1, 2, 3}),
                image("b.png", "image/png", new byte[] {4, 5, 6})))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].order").value(1))
                .andExpect(jsonPath("$[1].order").value(2));
    }

    @Test
    @DisplayName("업로드한 파일이 실제로 디스크에 저장된다")
    void upload_success_writesFileToDisk() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);

        upload(webtoon.getId(), ep.getId(), List.of(image("a.jpg", "image/jpeg", new byte[] {1, 2, 3})))
                .andExpect(status().isOk());

        Path saved = episodeImageStorage.resolveEpisodeDir(webtoon.getId(), ep.getId()).resolve("1.jpg");
        assertTrue(Files.exists(saved));
    }

    @Test
    @DisplayName("재업로드하면 기존 이미지를 전부 지우고 새 이미지로 교체한다")
    void upload_reupload_replacesAllImages() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);
        upload(webtoon.getId(), ep.getId(), List.of(
                image("a.jpg", "image/jpeg", new byte[] {1}),
                image("b.jpg", "image/jpeg", new byte[] {2})))
                .andExpect(status().isOk());

        upload(webtoon.getId(), ep.getId(), List.of(image("c.png", "image/png", new byte[] {3})))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].order").value(1));

        assertEquals(1, episodeImageRepository.countByEpisodeId(ep.getId()));
        assertFalse(Files.exists(episodeImageStorage.resolveEpisodeDir(webtoon.getId(), ep.getId()).resolve("2.jpg")));
    }

    @Test
    @DisplayName("존재하지 않는 회차면 404")
    void upload_episodeNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();

        upload(webtoon.getId(), 0L, List.of(image("a.jpg", "image/jpeg", new byte[] {1})))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("회차가 다른 작품 소속이면 404")
    void upload_episodeOfOtherWebtoon_returns404() throws Exception {
        Webtoon webtoonA = newWebtoon();
        Webtoon webtoonB = newWebtoon();
        Episode epOfA = newEpisode(webtoonA, 1, "프롤로그", EpisodeStatus.DRAFT);

        upload(webtoonB.getId(), epOfA.getId(), List.of(image("a.jpg", "image/jpeg", new byte[] {1})))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("PREVIEW 상태 회차에 업로드하면 409")
    void upload_previewEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW);

        upload(webtoon.getId(), ep.getId(), List.of(image("a.jpg", "image/jpeg", new byte[] {1})))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PUBLIC 상태 회차에 업로드하면 409")
    void upload_publicEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.PUBLIC);

        upload(webtoon.getId(), ep.getId(), List.of(image("a.jpg", "image/jpeg", new byte[] {1})))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("파일을 하나도 보내지 않으면 400")
    void upload_noFiles_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);

        upload(webtoon.getId(), ep.getId(), List.of())
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("지원하지 않는 확장자면 400")
    void upload_unsupportedExtension_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);

        upload(webtoon.getId(), ep.getId(), List.of(image("a.gif", "image/gif", new byte[] {1})))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("파일 하나가 10MB를 초과하면 400")
    void upload_fileTooLarge_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);
        byte[] tooBig = new byte[10 * 1024 * 1024 + 1];

        upload(webtoon.getId(), ep.getId(), List.of(image("a.jpg", "image/jpeg", tooBig)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("301장을 보내면 400 (최대 300장 초과)")
    void upload_tooManyFiles_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그", EpisodeStatus.DRAFT);
        List<MockMultipartFile> files = new ArrayList<>();
        for (int i = 0; i < 301; i++) {
            files.add(image(i + ".jpg", "image/jpeg", new byte[] {1}));
        }

        upload(webtoon.getId(), ep.getId(), files)
                .andExpect(status().isBadRequest());
    }
}
