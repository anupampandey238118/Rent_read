package com.crio.rent_read.exception;


import com.crio.rent_read.dto.response.ApiError;
import org.springframework.http.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ControllerAdvice
public class GlobalExceptionHandler {
    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException ex) {
        ApiError e = new ApiError(ex.getMessage(), HttpStatus.NOT_FOUND.name(), LocalDateTime.now());
        log.error("NotFound: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiError> handleBad(BadRequestException ex) {
        ApiError e = new ApiError(ex.getMessage(), HttpStatus.BAD_REQUEST.name(), LocalDateTime.now());
        log.error("BadRequest: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> handleIllegal(IllegalArgumentException ex) {
        ApiError e = new ApiError(ex.getMessage(), HttpStatus.BAD_REQUEST.name(), LocalDateTime.now());
        log.error("IllegalArgument: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> handleAccess(AccessDeniedException ex) {
        ApiError e = new ApiError("Access Denied: You don't have permission to perform this action", HttpStatus.FORBIDDEN.name(), LocalDateTime.now());
        log.error("AccessDenied: {}", ex.getMessage());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(e);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handleValidation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream().findFirst().map(fe -> fe.getDefaultMessage()).orElse("Validation error");
        ApiError e = new ApiError(msg, HttpStatus.BAD_REQUEST.name(), LocalDateTime.now());
        log.error("Validation failed: {}", msg);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handleAll(Exception ex) {
        ApiError e = new ApiError("Internal Server Error", HttpStatus.INTERNAL_SERVER_ERROR.name(), LocalDateTime.now());
        log.error("Internal error", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
    }
}
