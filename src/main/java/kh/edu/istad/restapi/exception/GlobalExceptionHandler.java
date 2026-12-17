package kh.edu.istad.restapi.exception;

import ch.qos.logback.classic.util.LogbackMDCAdapter;
import kh.edu.istad.restapi.dto.UserResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ProblemDetail handleValidationException(
            MethodArgumentNotValidException e
    ){
        return e.getBody();
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> responseHandleException(ResponseStatusException ex) {
        log.error("Response Status Exception");
        log.error(ex.getStatusCode().toString());
        log.error(ex.getReason());
        Map<String, Object> response = new HashMap<>();
        response.put("message", ex.getMessage());
        response.put("statusCode", ex.getStatusCode());
        response.put("reason", ex.getReason());

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }
}
