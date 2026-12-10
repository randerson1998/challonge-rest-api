package com.bbxscot.challonge_rest_api.model.tournament;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class StationOptions {
    private boolean autoAssign;
    private boolean onlyStartMatchesWithAssignedStations;
}
