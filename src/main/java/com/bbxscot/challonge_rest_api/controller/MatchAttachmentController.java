package com.bbxscot.challonge_rest_api.controller;

import com.bbxscot.challonge_rest_api.service.ChallongeService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class MatchAttachmentController {

    private final ChallongeService challongeService;

    public MatchAttachmentController(ChallongeService challongeService){
        this.challongeService = challongeService;
    }

    @GetMapping("/tournament/{tournament_id}/matches/{match_id}/attachment")
    public Map<?, ?> getStations(@PathVariable String tournament_id, @PathVariable String match_id, @RegisteredOAuth2AuthorizedClient("challonge") OAuth2AuthorizedClient authorizedClient){
        return challongeService.getMatchAttachments(authorizedClient, tournament_id, match_id);
    }

}
