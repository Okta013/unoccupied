package ru.anikeeva.unoccupied.exeptions;

import jakarta.servlet.http.HttpServletRequest;
import java.time.Instant;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
  @ExceptionHandler(EmptyJwtSubjectException.class)
  public ResponseEntity<ErrorResponse> handleInvalidJwtException(EmptyJwtSubjectException ex,
      HttpServletRequest request) {
    log.error("Перехвачен EmptyJwtSubjectException: {} | URI: {}", ex.getMessage(),
        request.getRequestURI());
    ErrorResponse error = new ErrorResponse(
        Instant.now(),
        HttpStatus.BAD_REQUEST.value(),
        HttpStatus.BAD_REQUEST.getReasonPhrase(),
        ex.getMessage(),
        request.getRequestURI()
    );
    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
  }

}