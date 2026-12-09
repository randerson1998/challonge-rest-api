package com.bbxscot.challonge_rest_api.model.user;

import com.bbxscot.challonge_rest_api.model.Attributes;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data

@JsonIgnoreProperties(ignoreUnknown = true)
public class User implements Attributes {
    private String email;
    private String username;
    private String imageUrl;
}
