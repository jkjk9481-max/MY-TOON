package com.mytoon.backend.webtoon.service;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.user.entity.User;
import com.mytoon.backend.user.repository.UserRepository;
import com.mytoon.backend.webtoon.entity.Episode;
import com.mytoon.backend.webtoon.entity.EpisodePurchase;
import com.mytoon.backend.webtoon.entity.EpisodeStatus;
import com.mytoon.backend.webtoon.repository.EpisodePurchaseRepository;
import com.mytoon.backend.webtoon.repository.EpisodeRepository;

import lombok.RequiredArgsConstructor;

// PREVIEW 회차를 잉크로 구매. 이미 구매했으면 잉크를 건드리지 않고 그대로 성공 처리된다 (재구매 없음).
// "잉크 차감 + 구매기록 INSERT"만 TransactionTemplate으로 좁게 묶는다 (EpisodeImageService.upload()와 같은 이유:
// 메서드 전체를 @Transactional로 걸면 같은 클래스 안에서 호출하는 self-invocation 문제도 있고, 트랜잭션 경계를
// 필요한 구간으로 좁혀두는 게 더 명확하다).
@Service
@RequiredArgsConstructor
public class EpisodePurchaseService {

    private static final int INK_COST = 2;

    private final EpisodeRepository episodeRepository;
    private final EpisodePurchaseRepository episodePurchaseRepository;
    private final UserRepository userRepository;
    private final TransactionTemplate transactionTemplate;

    public int purchase(Long userId, Long webtoonId, Long episodeId) {
        Episode episode = episodeRepository.findByIdAndWebtoonId(episodeId, webtoonId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "존재하지 않는 회차입니다."));

        // TODO 1: episode.getStatus()가 PREVIEW가 아니면 ResponseStatusException(HttpStatus.CONFLICT, ...) 던지기
        // (구매 대상이 아닌 회차 - DRAFT/PUBLIC)
        if(!EpisodeStatus.PREVIEW.equals(episode.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT , "미리보기 회차가 아닙니다.");
        }


        // TODO 2: episodePurchaseRepository.existsByUserIdAndEpisodeId(userId, episodeId)가 true면
        // 이미 구매한 회차이므로 잉크를 건드리지 않고 그냥 현재 잔액을 반환하고 끝내기
        // (힌트: userRepository.findById(userId).orElseThrow().getInkBalance() 로 현재 잔액을 읽을 수 있음)
        if(episodePurchaseRepository.existsByUserIdAndEpisodeId(userId, episodeId)) {
            return userRepository.findById(userId)
                    .orElseThrow().getInkBalance();
        }


        User user = userRepository.findById(userId).orElseThrow();

        // TODO 3: user.getInkBalance()가 INK_COST보다 작으면 ResponseStatusException(HttpStatus.CONFLICT, ...) 던지기
        // (잉크 부족 - 프론트는 이 상태를 보고 "충전하기"로 분기)
        if(user.getInkBalance() < INK_COST) {
            throw new ResponseStatusException(HttpStatus.CONFLICT , "잉크가 부족합니다");
        }


        try {
            return transactionTemplate.execute(status -> {
                // 이 람다 안이 하나의 트랜잭션이다. 경쟁에서 져서 예외가 나면 이 트랜잭션 전체가 롤백된다
                user.spendInk(INK_COST); // 메모리에있는 User객체의 잉크 필드값을 2줄인다 , 즉시 DB로 날라가는것이 아니라 , 나중에 UPDATE해야함
                episodePurchaseRepository.save(EpisodePurchase.builder().user(user).episode(episode).build()); // 새 구매 기록 객체를 저장해달라고 요청하는거임 , 이것도 즉시 DB로 날라가는것이아님
                episodePurchaseRepository.flush(); // 할 일 목록에 쌓여있던 (UPDATE + INSERT)들을 당장 실제로 DB에 전송하라고함 만약 INSERT가 UNIQUE 위반이면
                // 거의 동시에 들어온 다른요청이 이미 같으 구매 기록을 넣어버린 상황이면 - DB가 거부하고 예외가 터짐
                return user.getInkBalance();
            });
        } catch (DataIntegrityViolationException e) { // 이게 터졌다는건 이 요청의 트랜잭션 전체가 롤백됐다는 뜻
            // TODO 5: 거의 동시에 들어온 다른 요청이 먼저 구매를 끝낸 경우. 이 트랜잭션은 통째로 롤백되어
            // 잉크 차감도 취소됐다. 결과적으로 이미 구매가 성립된 상태이므로 에러 대신 현재(=다른 요청이
            // 차감한 뒤의) 잔액을 다시 읽어서 반환하기
            return userRepository.findById(userId).orElseThrow().getInkBalance();
        }
    }
}
