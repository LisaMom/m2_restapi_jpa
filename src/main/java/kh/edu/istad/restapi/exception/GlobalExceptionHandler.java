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

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({MethodArgumentNotValidException.class})
    public ProblemDetail handleValidationException(
            MethodArgumentNotValidException e
    ){
       List<Map<String, Object>> errors = new ArrayList<>();
       e.getFieldErrors().forEach((error)->{
           Map<String, Object> map = new HashMap<>();
           map.put("field", error.getField());
           map.put("message", error.getDefaultMessage());
           errors.add(map);
       });

       ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
               e.getStatusCode(),
               "Request content is invalid"
       );
       problemDetail.setProperty("errors", errors);
       return problemDetail;
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatusException(
            ResponseStatusException ex)
    {

        RestErrorResponse<?> response = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .status(HttpStatus.valueOf(ex.getStatusCode().value()))
                .timestamp(LocalDateTime.now())
                .details(ex.getReason())
                .build();

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }
}
