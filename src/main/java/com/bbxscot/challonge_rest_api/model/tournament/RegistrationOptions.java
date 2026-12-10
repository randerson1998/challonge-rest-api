package com.bbxscot.challonge_rest_api.model.tournament;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RegistrationOptions {
    private boolean openSignup;
    private int signupCap;
    private int checkInDuration;
}
