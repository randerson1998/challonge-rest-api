package com.bbxscot.challonge_rest_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@lombok.Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Data<T> {
    private String id;
    private String type;
    private T attributes;
}
