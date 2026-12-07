package com.mytoon.backend.webtoon.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mytoon.backend.webtoon.controller.dto.PurchaseHistoryResponse;
import com.mytoon.backend.webtoon.service.EpisodePurchaseQueryService;

import lombok.RequiredArgsConstructor;

// "로그인한 나"의 구매 내역. URL은 user 패키지의 MeController와 같은 /api/me 아래지만,
// 구매 내역(EpisodePurchase)은 webtoon 도메인 소유라 컨트롤러도 이 패키지에 둔다
// (user 패키지가 webtoon 패키지를 참조하는 역방향 의존을 만들지 않기 위해).
@RestController
@RequestMapping("/api/me")
@RequiredArgsConstructor
public class MePurchaseController {

    private final EpisodePurchaseQueryService episodePurchaseQueryService;

    @GetMapping("/purchases")
    public List<PurchaseHistoryResponse> purchases(Authentication authentication) {
        Long userId = (Long) authentication.getPrincipal();
        return episodePurchaseQueryService.getPurchaseHistory(userId);
    }
}
