package com.bbxscot.challonge_rest_api.model.tournament;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RoundRobinOptions {
    private int iterations;
    private String ranking;
    private int ptsForGameWin;
    private int ptsForGameTie;
    private int ptsForMatchWin;
    private double ptsForMatchTie;
}
