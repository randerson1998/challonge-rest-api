package com.bbxscot.challonge_rest_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@lombok.Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ChallongeResponse<T> {
    private Data<T> data;
}