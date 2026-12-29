package com.recipick.global.error;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.util.Map;
import java.util.UUID;
import org.springframework.http.HttpStatus;

public record ApiErrorResponse(
        OffsetDateTime timestamp,
        int status,
        String code,
        String message,
        String path,
        Map<String, Object> details,
        String traceId
) {

    public static ApiErrorResponse from(ErrorCode errorCode, String path){
        return of(errorCode.getStatus(), errorCode.getCode(), errorCode.getMessage(), path);
    }

    public static ApiErrorResponse of(HttpStatus status, String code, String message, String path){
        return new ApiErrorResponse(
                OffsetDateTime.now(),
                status.value(), code, message, path, Map.of(), UUID.randomUUID().toString());

    }

}
