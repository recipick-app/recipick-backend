package com.recipick.global.error;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {

    @org.springframework.web.bind.annotation.ExceptionHandler(BaseException.class)
    public ResponseEntity<ApiErrorResponse> handleBaseException(
            BaseException exception,
            HttpServletRequest request
    ){
        ErrorCode errorCode = exception.getErrorCode();
        ApiErrorResponse body = ApiErrorResponse.from(errorCode, request.getRequestURI());

        return ResponseEntity.status(errorCode.getStatus()).body(body);
    }

}
