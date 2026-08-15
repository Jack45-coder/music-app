package com.jackwave.app.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JamendoHeaders {
    private String status;
    private Integer code;
    private String error_message;
    private String warnings;
    private Integer results_count;
    private String next;
}
