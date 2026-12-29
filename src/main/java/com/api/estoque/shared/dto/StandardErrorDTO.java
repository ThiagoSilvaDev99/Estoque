package com.api.estoque.shared.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record StandardErrorDTO(
        Instant timestamp,
        Integer status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
    public StandardErrorDTO(Instant timestamp, Integer status, String error, String message, String path){
        this(timestamp, status, error, message, path, null);
    }
}
