package com.bbxscot.challonge_rest_api.model.tournament;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.ArrayList;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Tournament {
    private String name;
    private String url;
    private String tournament_type;
    private String game_name;
    @JsonProperty("private")
    private boolean myprivate;
    private String startsAt;
    private String description;
    private Notifications notifications;
    private MatchOptions matchOptions;
    private RegistrationOptions registrationOptions;
    private SeedingOptions seedingOptions;
    private StationOptions stationOptions;
    private boolean groupStageEnabled;
    private GroupStageOptions groupStageOptions;
    private DoubleEliminationOptions doubleEliminationOptions;
    private RoundRobinOptions roundRobinOptions;
    private SwissOptions swissOptions;
    private FreeForAllOptions freeForAllOptions;
    private ArrayList<String> tieBreaks;
}
