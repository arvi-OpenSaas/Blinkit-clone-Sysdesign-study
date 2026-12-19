package com.quickcommerce.common.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;

@Getter
@AllArgsConstructor
public class ErrorResponse {

    private final int status;
    private final String errorCode;
    private final String message;
    private final Instant timestamp;
}
