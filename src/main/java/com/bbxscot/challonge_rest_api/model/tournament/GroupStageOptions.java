package com.bbxscot.challonge_rest_api.model.tournament;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import java.util.ArrayList;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class GroupStageOptions {
    private String stageType;
    private int groupSize;
    private int participantCountToAdvancePerGroup;
    private int rrIterations;
    private String rankedBy;
    private int rrPtsForMatchWin;
    private double rrPtsForMatchTie;
    private int rrPtsForGameWin;
    private int rrPtsForGameTie;
    private boolean splitParticipants;
    private int swissRounds;
    private int ptsForMatchWin;
    private double ptsForMatchTie;
    private int ptsForGameWin;
    private int ptsForGameTie;
    private int ptsForBye;
    private ArrayList<String> tieBreaks;
}
