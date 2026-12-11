package com.mytoon.backend.webtoon.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.mytoon.backend.webtoon.controller.dto.CharacterCodexResponse;
import com.mytoon.backend.webtoon.service.CharacterDiscoveryService;
import com.mytoon.backend.webtoon.service.CharacterQueryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/webtoons/{webtoonId}/characters")
@RequiredArgsConstructor
public class CharacterController {

    private final CharacterQueryService characterQueryService;
    private final CharacterDiscoveryService characterDiscoveryService;

    @GetMapping
    public List<CharacterCodexResponse> list(@PathVariable Long webtoonId, Authentication authentication) {
        if (!isLoggedIn(authentication)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        Long userId = (Long) authentication.getPrincipal();
        return characterQueryService.list(webtoonId, userId);
    }

    @PostMapping("/{characterId}/collect")
    public void collect(@PathVariable Long webtoonId, @PathVariable Long characterId, Authentication authentication) {
        if (!isLoggedIn(authentication)) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "로그인이 필요합니다.");
        }
        Long userId = (Long) authentication.getPrincipal();
        characterDiscoveryService.collect(userId, webtoonId, characterId);
    }

    private boolean isLoggedIn(Authentication authentication) {
        return authentication != null
                && authentication.isAuthenticated()
                && !(authentication instanceof AnonymousAuthenticationToken);
    }
}
