package com.bbxscot.challonge_rest_api.controller;

import com.bbxscot.challonge_rest_api.service.ChallongeService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ParticipantController {

    private final ChallongeService challongeService;

    public ParticipantController(ChallongeService challongeService){
        this.challongeService = challongeService;
    }

    @GetMapping("/tournament/{tournament_id}/participants")
    public Map<?, ?> getParticipants(@PathVariable String tournament_id, @RegisteredOAuth2AuthorizedClient("challonge") OAuth2AuthorizedClient authorizedClient){
        return challongeService.getParticipants(authorizedClient, tournament_id);
    }

}
