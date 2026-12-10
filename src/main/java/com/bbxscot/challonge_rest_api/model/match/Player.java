package com.bbxscot.challonge_rest_api.model.match;

import com.bbxscot.challonge_rest_api.model.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@lombok.Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Player {
    private Data data;
}
