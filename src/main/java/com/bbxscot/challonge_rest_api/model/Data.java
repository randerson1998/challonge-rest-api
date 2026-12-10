package com.bbxscot.challonge_rest_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import java.util.Optional;

@lombok.Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Data<T> {
    private String id;
    private String type;
    private Optional<T> attributes;
}
