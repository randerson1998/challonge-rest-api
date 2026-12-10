package com.bbxscot.challonge_rest_api.controller;

import com.bbxscot.challonge_rest_api.service.ChallongeService;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class StationQueuersController {

    private final ChallongeService challongeService;

    public StationQueuersController(ChallongeService challongeService){
        this.challongeService = challongeService;
    }

    @GetMapping("/matches/{tournament_id}/queuer/{station_id}")
    public Map<?, ?> getStationQueuer(@PathVariable String tournament_id, @PathVariable String station_id,
                                      @RegisteredOAuth2AuthorizedClient("challonge") OAuth2AuthorizedClient authorizedClient){
        return challongeService.getStationQueuers(authorizedClient, tournament_id, station_id);
    }

}
