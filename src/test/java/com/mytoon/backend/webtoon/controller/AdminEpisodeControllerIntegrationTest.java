package com.mytoon.backend.webtoon.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import com.mytoon.backend.webtoon.entity.EpisodeImage;
import com.mytoon.backend.webtoon.repository.EpisodeImageRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.web.servlet.MockMvc;

import com.mytoon.backend.security.JwtTokenProvider;
import com.mytoon.backend.user.entity.Role;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.entity.Webtoon;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;
import com.mytoon.backend.webtoon.repository.WebtoonRepository;

// 실제 Postgres로 Controller->Service->Repository 전체 경로를 돌려서, 회차 등록의
// 비즈니스 규칙(번호 건너뛰기 금지 409, 제목 중복 409, 존재하지 않는 작품 404)이 실제로 지켜지는지 확인한다.
@SpringBootTest
@AutoConfigureMockMvc
class AdminEpisodeControllerIntegrationTest {

    private static final String TITLE_PREFIX = "테스트작품-";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private WebtoonRepository webtoonRepository;

    @Autowired
    private EpisodeRepository episodeRepository;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private EpisodeImageRepository episodeImageRepository;

    @AfterEach
    void cleanUp() {
        jdbcTemplate.update(
                "DELETE FROM episodes WHERE webtoon_id IN (SELECT id FROM webtoons WHERE title LIKE '" + TITLE_PREFIX + "%')");
        webtoonRepository.findAll().stream()
                .filter(w -> w.getTitle().startsWith(TITLE_PREFIX))
                .forEach(webtoonRepository::delete);
    }

    private String adminAuthHeader() {
        return "Bearer " + jwtTokenProvider.generateAccessToken(1L, Role.ADMIN);
    }

    private Webtoon newWebtoon() {
        return webtoonRepository.save(Webtoon.builder().title(TITLE_PREFIX + UUID.randomUUID()).authorName("도윤").build());
    }

    @Test
    @DisplayName("1화를 정상 등록하면 201과 DRAFT 상태를 반환한다")
    void create_firstEpisode_returns201AndDraft() throws Exception {
        Webtoon webtoon = newWebtoon();

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":1,\"title\":\"프롤로그\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.episodeNumber").value(1))
                .andExpect(jsonPath("$.title").value("프롤로그"))
                .andExpect(jsonPath("$.status").value("DRAFT"))
                .andExpect(jsonPath("$.webtoonId").value(webtoon.getId()));
    }

    @Test
    @DisplayName("존재하지 않는 작품에 등록하면 404")
    void create_webtoonNotFound_returns404() throws Exception {
        mockMvc.perform(post("/api/admin/webtoons/0/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":1,\"title\":\"프롤로그\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("마지막 번호 + 1이 아니면 409 (건너뛰기)")
    void create_skippedNumber_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(1).title("1화").status(EpisodeStatus.DRAFT).build());

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":3,\"title\":\"3화\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("이미 쓰인 번호를 다시 등록하면 409")
    void create_duplicateNumber_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(1).title("1화").status(EpisodeStatus.DRAFT).build());

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":1,\"title\":\"또 1화\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("같은 작품 안에서 제목이 중복되면 409")
    void create_duplicateTitleInSameWebtoon_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(1).title("프롤로그").status(EpisodeStatus.DRAFT).build());

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":2,\"title\":\"프롤로그\"}"))
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("다른 작품이면 같은 제목이어도 등록할 수 있다")
    void create_sameTitleInDifferentWebtoon_returns201() throws Exception {
        Webtoon webtoonA = newWebtoon();
        Webtoon webtoonB = newWebtoon();
        episodeRepository.save(Episode.builder()
                .webtoon(webtoonA).episodeNumber(1).title("프롤로그").status(EpisodeStatus.DRAFT).build());

        mockMvc.perform(post("/api/admin/webtoons/" + webtoonB.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":1,\"title\":\"프롤로그\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("제목이 공백이면 400")
    void create_blankTitle_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":1,\"title\":\"   \"}"))
                .andExpect(status().isBadRequest());
    }

    private Episode newEpisode(Webtoon webtoon, int number, String title) {
        return episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(title).status(EpisodeStatus.DRAFT).build());
    }

    private EpisodeImage saveImage(Episode episode) {
        return episodeImageRepository.save(EpisodeImage.builder()
                .episode(episode).order(1).path("그 시절").build());
    }

    private org.springframework.test.web.servlet.ResultActions patchTitle(Long webtoonId, Long episodeId, String title) throws Exception {
        return mockMvc.perform(patch("/api/admin/webtoons/" + webtoonId + "/episodes/" + episodeId)
                .header("Authorization", adminAuthHeader())
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"" + title + "\"}"));
    }

    @Test
    @DisplayName("제목을 정상 수정하면 200과 바뀐 제목을 반환한다")
    void updateTitle_success_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchTitle(webtoon.getId(), ep.getId(), "새 제목")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("새 제목"));
    }

    @Test
    @DisplayName("자기 제목 그대로 수정해도 200 (자기 자신은 중복 검사에서 제외)")
    void updateTitle_sameTitleAsSelf_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchTitle(webtoon.getId(), ep.getId(), "프롤로그")
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("같은 작품의 다른 회차와 제목이 겹치면 409")
    void updateTitle_duplicateWithOtherEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep1 = newEpisode(webtoon, 1, "프롤로그");
        newEpisode(webtoon, 2, "새로운 시작");

        patchTitle(webtoon.getId(), ep1.getId(), "새로운 시작")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("존재하지 않는 회차면 404")
    void updateTitle_episodeNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();

        patchTitle(webtoon.getId(), 0L, "제목")
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("존재하지 않는 작품이면 404")
    void updateTitle_webtoonNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchTitle(0L, ep.getId(), "제목")
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("회차가 다른 작품 소속이면 404 (작품 범위 검사)")
    void updateTitle_episodeOfOtherWebtoon_returns404() throws Exception {
        Webtoon webtoonA = newWebtoon();
        Webtoon webtoonB = newWebtoon();
        Episode epOfA = newEpisode(webtoonA, 1, "프롤로그");

        patchTitle(webtoonB.getId(), epOfA.getId(), "제목")
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("제목이 공백이면 400")
    void updateTitle_blankTitle_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchTitle(webtoon.getId(), ep.getId(), "   ")
                .andExpect(status().isBadRequest());
    }

    private Episode newEpisodeWithStatus(Webtoon webtoon, int number, String title, EpisodeStatus status) {
        return episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(title).status(status).build());
    }

    private org.springframework.test.web.servlet.ResultActions patchStatus(Long webtoonId, Long episodeId, String body) throws Exception {
        return mockMvc.perform(patch("/api/admin/webtoons/" + webtoonId + "/episodes/" + episodeId + "/status")
                .header("Authorization", adminAuthHeader())
                .contentType(MediaType.APPLICATION_JSON)
                .content(body));
    }

    @Test
    @DisplayName("DRAFT -> PREVIEW 는 200")
    void updateStatus_draftToPreview_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PREVIEW"));
    }

    @Test
    @DisplayName("PREVIEW -> PUBLIC 은 200")
    void updateStatus_previewToPublic_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithStatus(webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW);
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PUBLIC\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PUBLIC"));
    }

    @Test
    @DisplayName("DRAFT -> PUBLIC 직행도 200")
    void updateStatus_draftToPublic_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PUBLIC\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PUBLIC"));
    }

    @Test
    @DisplayName("PREVIEW -> DRAFT 처럼 뒤로 가면 409")
    void updateStatus_backward_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithStatus(webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"DRAFT\"}")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("PUBLIC -> PREVIEW 도 409")
    void updateStatus_publicToPreview_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithStatus(webtoon, 1, "프롤로그", EpisodeStatus.PUBLIC);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("같은 상태로 요청하면 409 (관리자 실수를 알려준다)")
    void updateStatus_sameStatus_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithStatus(webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("없는 회차는 404")
    void updateStatus_episodeNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();

        patchStatus(webtoon.getId(), 0L, "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isNotFound());
    }

    private Episode newEpisodeWithFreeReleaseAt(
            Webtoon webtoon, int number, String title, EpisodeStatus status, java.time.LocalDate freeReleaseAt) {
        return episodeRepository.save(Episode.builder()
                .webtoon(webtoon).episodeNumber(number).title(title).status(status)
                .freeReleaseAt(freeReleaseAt).build());
    }

    @Test
    @DisplayName("DRAFT -> PREVIEW 전환하면 free_release_at이 오늘+7일로 자동 설정된다")
    void updateStatus_draftToPreview_setsFreeReleaseAtSevenDaysLater() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.freeReleaseAt").value(java.time.LocalDate.now().plusDays(7).toString()));
    }

    @Test
    @DisplayName("예약일이 아직 안 된 PREVIEW 회차는 수동 PUBLIC 전환도 409")
    void updateStatus_previewToPublic_beforeFreeReleaseDate_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithFreeReleaseAt(
                webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW, java.time.LocalDate.now().plusDays(1));
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PUBLIC\"}")
                .andExpect(status().isConflict());
    }

    @Test
    @DisplayName("예약일이 지난 PREVIEW 회차는 수동 PUBLIC 전환이 그대로 허용된다")
    void updateStatus_previewToPublic_afterFreeReleaseDate_returns200() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisodeWithFreeReleaseAt(
                webtoon, 1, "프롤로그", EpisodeStatus.PREVIEW, java.time.LocalDate.now().minusDays(1));
        saveImage(ep);

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"PUBLIC\"}")
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("PUBLIC"));
    }

    @Test
    @DisplayName("다른 작품 소속 회차는 404")
    void updateStatus_episodeOfOtherWebtoon_returns404() throws Exception {
        Webtoon webtoonA = newWebtoon();
        Webtoon webtoonB = newWebtoon();
        Episode epOfA = newEpisode(webtoonA, 1, "프롤로그");

        patchStatus(webtoonB.getId(), epOfA.getId(), "{\"status\":\"PREVIEW\"}")
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("status 값이 없으면 400")
    void updateStatus_missingStatus_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchStatus(webtoon.getId(), ep.getId(), "{}")
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("존재하지 않는 status 값이면 400")
    void updateStatus_unknownStatus_returns400() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "프롤로그");

        patchStatus(webtoon.getId(), ep.getId(), "{\"status\":\"HIDDEN\"}")
                .andExpect(status().isBadRequest());
    }

    private org.springframework.test.web.servlet.ResultActions deleteEpisode(Long webtoonId, Long episodeId) throws Exception {
        return mockMvc.perform(delete("/api/admin/webtoons/" + webtoonId + "/episodes/" + episodeId)
                .header("Authorization", adminAuthHeader()));
    }

    @Test
    @DisplayName("마지막 회차이면서 DRAFT면 204로 삭제된다")
    void delete_lastDraftEpisode_returns204() throws Exception {
        Webtoon webtoon = newWebtoon();
        newEpisode(webtoon, 1, "1화");
        Episode last = newEpisode(webtoon, 2, "2화");

        deleteEpisode(webtoon.getId(), last.getId())
                .andExpect(status().isNoContent());

        org.junit.jupiter.api.Assertions.assertFalse(episodeRepository.findById(last.getId()).isPresent());
    }

    @Test
    @DisplayName("마지막 회차이면 PREVIEW도 삭제할 수 있다")
    void delete_lastPreviewEpisode_returns204() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode last = newEpisodeWithStatus(webtoon, 1, "1화", EpisodeStatus.PREVIEW);

        deleteEpisode(webtoon.getId(), last.getId())
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("PUBLIC 회차는 마지막이어도 409")
    void delete_publicEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode last = newEpisodeWithStatus(webtoon, 1, "1화", EpisodeStatus.PUBLIC);

        deleteEpisode(webtoon.getId(), last.getId())
                .andExpect(status().isConflict());

        org.junit.jupiter.api.Assertions.assertTrue(episodeRepository.findById(last.getId()).isPresent());
    }

    @Test
    @DisplayName("마지막 회차가 아니면 409 (번호 구멍 방지)")
    void delete_notLastEpisode_returns409() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode first = newEpisode(webtoon, 1, "1화");
        newEpisode(webtoon, 2, "2화");

        deleteEpisode(webtoon.getId(), first.getId())
                .andExpect(status().isConflict());

        org.junit.jupiter.api.Assertions.assertTrue(episodeRepository.findById(first.getId()).isPresent());
    }

    @Test
    @DisplayName("없는 회차는 404")
    void delete_episodeNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();

        deleteEpisode(webtoon.getId(), 0L)
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("없는 작품은 404")
    void delete_webtoonNotFound_returns404() throws Exception {
        Webtoon webtoon = newWebtoon();
        Episode ep = newEpisode(webtoon, 1, "1화");

        deleteEpisode(0L, ep.getId())
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("다른 작품 소속 회차는 404")
    void delete_episodeOfOtherWebtoon_returns404() throws Exception {
        Webtoon webtoonA = newWebtoon();
        Webtoon webtoonB = newWebtoon();
        Episode epOfA = newEpisode(webtoonA, 1, "1화");

        deleteEpisode(webtoonB.getId(), epOfA.getId())
                .andExpect(status().isNotFound());

        org.junit.jupiter.api.Assertions.assertTrue(episodeRepository.findById(epOfA.getId()).isPresent());
    }

    @Test
    @DisplayName("삭제 후 같은 번호로 다시 등록할 수 있다 (번호 구멍이 안 생겼다는 증거)")
    void delete_thenRecreateSameNumber_returns201() throws Exception {
        Webtoon webtoon = newWebtoon();
        newEpisode(webtoon, 1, "1화");
        Episode last = newEpisode(webtoon, 2, "2화");

        deleteEpisode(webtoon.getId(), last.getId())
                .andExpect(status().isNoContent());

        mockMvc.perform(post("/api/admin/webtoons/" + webtoon.getId() + "/episodes")
                        .header("Authorization", adminAuthHeader())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"episodeNumber\":2,\"title\":\"2화\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("PUBLIC이면서 마지막 회차가 아니어도 공개 검사가 먼저 걸려 409")
    void delete_publicEpisodeThatIsNotLast_returns409WithPublicReason() throws Exception {
        Webtoon webtoon = newWebtoon(); // 테스트용 작품 하나 만듬
        Episode first = newEpisodeWithStatus(webtoon, 1, "1화", EpisodeStatus.PUBLIC);
        // 1화는 PUBLIC 상태 , 2화는 기본적으로 DRAFT 상태로 만듬 이렇게하면 1화는 공개됐지만 마지막이 아닌 상태가 된다
        newEpisode(webtoon, 2, "2화");

        deleteEpisode(webtoon.getId(), first.getId()) // 1화를 삭제 시도
                .andExpect(status().isConflict())
                .andExpect(status().reason("공개된 회차는 삭제할 수 없습니다."));

        // 두 가지 검증을함
        // 1.HTTP 상태 코드가 409인지 , 2.그 409의 구체적인 이유가 마지막 회차만 삭제할 수 있습니다 가 아니라 공개된 회차는 삭제할 수 없습니다인지

    }
}
