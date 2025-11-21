package com.knee_rehab.authenticationms.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResponseDTO<T> {
    @JsonProperty("status")
    private String status; // o usa HttpStatus si el producer lo serializa como objeto/enum

    @JsonProperty("message")
    private String message;

    @JsonProperty("data")
    private T data;
}
