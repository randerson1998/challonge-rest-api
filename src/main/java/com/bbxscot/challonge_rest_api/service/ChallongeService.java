package com.bbxscot.challonge_rest_api.service;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class ChallongeService {
    private static final MediaType VND_JSON = MediaType.valueOf("application/vnd.api+json");
    private static final String BASE_URL = "https://api.challonge.com/v2.1";
    private final RestClient restClient;

    public ChallongeService(RestClient.Builder restClientBuilder){
        this.restClient = restClientBuilder
                .baseUrl(BASE_URL)
                .defaultHeader(HttpHeaders.USER_AGENT, "challonge-rest-api")
                .defaultHeader("Authorization-Type", "v2")
                .defaultHeader(HttpHeaders.ACCEPT, MediaType.APPLICATION_JSON_VALUE)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, VND_JSON.toString())
                .build();
    }

    public Map<?, ?> getTournament(OAuth2AuthorizedClient authorizedClient, String tournamentId){
        String token = authorizedClient.getAccessToken().getTokenValue();

        return restClient.get()
                .uri("/tournaments/" + tournamentId + ".json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }

    public Map<?, ?> getMatches(OAuth2AuthorizedClient authorizedClient, String tournamentId){
        String token = authorizedClient.getAccessToken().getTokenValue();

        return restClient.get()
                .uri("/tournaments/" + tournamentId + "/matches.json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }

    public Map<?, ?> getMatchAttachments(OAuth2AuthorizedClient authorizedClient, String tournamentId, String matchId){
        String token = authorizedClient.getAccessToken().getTokenValue();

        return restClient.get()
                .uri("/tournaments/" + tournamentId + "/matches/" + matchId + "/attachments.json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }

    public Map<?, ?>getParticipants(OAuth2AuthorizedClient authorizedClient, String tournamentId){
        String token = authorizedClient.getAccessToken().getTokenValue();
        return restClient.get()
                .uri("/tournaments/" + tournamentId + "/participants.json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }

    public Map<?, ?>getStations(OAuth2AuthorizedClient authorizedClient, String tournamentId){
        String token = authorizedClient.getAccessToken().getTokenValue();
        return restClient.get()
                .uri("/tournaments/" + tournamentId + "/stations.json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }

    public Map<?, ?>getStationQueuers(OAuth2AuthorizedClient authorizedClient, String tournamentId, String stationId){
        String token = authorizedClient.getAccessToken().getTokenValue();
        return restClient.get()
                .uri("/tournaments/" + tournamentId + "/stations/" + stationId + "/station_queuers.json" )
                .headers(headers -> headers.setBearerAuth(token))
                .retrieve()
                .body(Map.class);
    }
}
