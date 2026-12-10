package com.bbxscot.challonge_rest_api.controller;

import com.bbxscot.challonge_rest_api.model.ChallongeResponse;
import com.bbxscot.challonge_rest_api.model.Data;
import com.bbxscot.challonge_rest_api.service.ChallongeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class HomeController {
    private final JsonMapper jsonMapper;

    @GetMapping("/")
    public String home(){
        return "Hello, Home!";
    }

    @GetMapping("/secured")
    public ChallongeResponse secured(@AuthenticationPrincipal OAuth2User principal) {
        return jsonMapper.convertValue(principal.getAttributes(), ChallongeResponse.class);
    }
}
