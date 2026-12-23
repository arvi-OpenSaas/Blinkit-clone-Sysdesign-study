package com.quickcommerce.common.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@JsonPropertyOrder({
        "status",
        "errorCode",
        "message",
        "timestamp",
        "fieldErrors"
})
public class ErrorResponse {

    private final int status;
    private final String errorCode;
    private final String message;
    private final Instant timestamp;
    private final Map<String, List<String>> fieldErrors;

    public ErrorResponse(int status, String errorCode, String message, Instant timestamp){
        this(status,errorCode,message,timestamp,Map.of());
    }

    public ErrorResponse(int status, String errorCode, String message, Instant timestamp,Map<String, List<String>> fieldErrors){
        this.status = status;
        this.errorCode = errorCode;
        this.message = message;
        this.timestamp = timestamp;
        //Need the nested list to be also immutable so we are doing deep immutability by
        //having copyMap as a List of copy. - List.copyOf will make nest object also immutable, Map.copyOf only make outer object immutability
        Map<String, List<String>> copiedErrors = new HashMap<>();
        for (Map.Entry<String, List<String>> e : fieldErrors.entrySet()) {
            copiedErrors.put(e.getKey(),List.copyOf(e.getValue()));
        }
        this.fieldErrors = Map.copyOf(copiedErrors);
    }
}
