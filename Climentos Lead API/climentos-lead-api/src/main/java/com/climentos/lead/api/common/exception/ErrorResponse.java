package com.climentos.lead.api.common.exception;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class ErrorResponse {

    private LocalDateTime timestamp;

    private int status;

    private boolean success;

    private String message;

    private Map<String, String> errors;

}