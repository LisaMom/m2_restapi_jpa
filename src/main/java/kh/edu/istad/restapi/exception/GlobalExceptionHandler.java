package kh.edu.istad.restapi.exception;

import ch.qos.logback.classic.util.LogbackMDCAdapter;
import kh.edu.istad.restapi.dto.UserResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<RestErrorResponse<String>> handleResponseStatusException(ResponseStatusException e) {
        RestErrorResponse<String> response = RestErrorResponse.<String>builder()
                .message("Business logic error, please check")
                .status(e.getStatusCode().value())
                .timestamp(LocalDateTime.now(ZoneOffset.UTC))
                .details(e.getReason())
                .build();

        return ResponseEntity.status(e.getStatusCode())
                .body(response);
    }
}

