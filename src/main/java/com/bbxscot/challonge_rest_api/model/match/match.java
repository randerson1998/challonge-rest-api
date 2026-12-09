package com.bbxscot.challonge_rest_api.model.match;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class match {
    private String state;
    private int round;
    private String identifier;
    private int suggested_play_order;
    private String scores;
    private List<int[]> score_in_sets;

   // @JsonProperty("points_by_participant")
    //private List<PointsByParticipants> pointsByParticipants;

   // private TimeStamps timeStamps;
    private int winner_id;




}
