package com.bbxscot.challonge_rest_api.controller;

import com.bbxscot.challonge_rest_api.service.ChallongeService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StationsController {

    private final ChallongeService challongeService;

    public StationsController(ChallongeService challongeService){
        this.challongeService = challongeService;
    }

    @GetMapping("/tournament/{tournament_id}/stations")
    public Map<?, ?> getStations(@PathVariable String tournament_id, @RegisteredOAuth2AuthorizedClient("challonge") OAuth2AuthorizedClient authorizedClient){
        return challongeService.getStations(authorizedClient, tournament_id);
    }

}
