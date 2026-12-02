package com.mytoon.backend.webtoon.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.webtoon.controller.dto.EpisodeImageOrderResponse;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodeImage;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.repository.EpisodeImageRepository;
import com.mytoon.backend.webtoon.repository.EpisodePurchaseRepository;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

// 독자(비회원/회원)용 회차 이미지 조회. 목록과 파일 모두 같은 권한 검사를 거친다.
@Slf4j
@Service
@RequiredArgsConstructor
public class EpisodeImageQueryService {

    private final EpisodeRepository episodeRepository;
    private final EpisodeImageRepository episodeImageRepository;
    private final EpisodeImageStorage episodeImageStorage;
    private final EpisodePurchaseRepository episodePurchaseRepository;

    public List<EpisodeImageOrderResponse> list(Long webtoonId, Long episodeId, Long userId) {
        checkReadable(webtoonId, episodeId, userId);

        return episodeImageRepository.findByEpisodeIdOrderByOrderAsc(episodeId).stream()
                .map(image -> new EpisodeImageOrderResponse(image.getOrder()))
                .toList();
    }

    public Resource load(Long webtoonId, Long episodeId, int order, Long userId) {
        checkReadable(webtoonId, episodeId, userId); // 이미지를 찾기 전에 권한부터 확인

        EpisodeImage image = episodeImageRepository.findByEpisodeIdAndOrder(episodeId, order)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 이미지입니다."));

        Path file = episodeImageStorage.resolve(image.getPath());
        if (!Files.isRegularFile(file)) { // DB 기록은 있는데 파일이 없는 상태 -> 개발자가 알 수 있게 로그를 남김
            log.error("회차 이미지 파일이 없습니다. episodeId={}, order={}, path={}", episodeId, order, image.getPath());
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 이미지입니다.");
        }
        return new FileSystemResource(file);
    }

    // 검사 순서가 중요하다: 존재 여부(404) -> PUBLIC 1화 허용 -> 비회원(401) -> PREVIEW 구매 여부(403)
    private void checkReadable(Long webtoonId, Long episodeId, Long userId) {
        Episode episode = episodeRepository.findByIdAndWebtoonId(episodeId, webtoonId)
                .filter(found -> found.getStatus() != EpisodeStatus.DRAFT) // DRAFT는 존재 자체를 숨김 , 회차를 조회 결과가 없는것처럼 만들어서 404가 나옴
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 회차입니다."));
        // 이 시점에는 회원이든 비회원이든 똑같고 userId를 아직 보지않는다
        // 403은 "존재는 알려줘도 되는 회차"인 PREVIEW에만 쓴다 , 회원에게 403을 주면 "작업 중인 5화가 있다"는 사실이 새어나간다

        if (episode.getStatus() == EpisodeStatus.PUBLIC && episode.getEpisodeNumber() == 1) {
            return;
        }

        if (userId == null) { // 비로그인 유저
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        if (episode.getStatus() == EpisodeStatus.PREVIEW
                && !episodePurchaseRepository.existsByUserIdAndEpisodeId(userId, episodeId)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "구매가 필요한 회차입니다.");
        }
    }
}
