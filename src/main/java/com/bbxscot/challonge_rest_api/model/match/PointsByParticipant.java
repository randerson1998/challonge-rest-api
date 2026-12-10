package com.bbxscot.challonge_rest_api.model.match;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.ArrayList;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PointsByParticipant {
    private int participantId;
    private ArrayList<Integer> scores;
}