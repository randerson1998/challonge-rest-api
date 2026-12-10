package com.bbxscot.challonge_rest_api.model.match;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.util.Date;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class Timestamps {
    private Date createdAt;
    private Date updatedAt;
}
