package com.bbxscot.challonge_rest_api.model.match;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Relationship {
    private Player player1;
    private Player player2;
}
