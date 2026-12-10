package com.bbxscot.challonge_rest_api.model.match;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.ArrayList;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Match {
    public String state;
    public int round;
    public String identifier;
    public int suggested_play_order;
    public String scores;
    public ArrayList<ArrayList<Integer>> score_in_sets;
    public ArrayList<PointsByParticipant> points_by_participant;
    public Timestamps timestamps;
    public int winner_id;
    public Relationship relationships;
}
