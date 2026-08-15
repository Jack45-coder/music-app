package com.jackwave.app.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class JamendoResponse {
    private JamendoHeaders headers;
    private List<JamendoTrack> results;
}
