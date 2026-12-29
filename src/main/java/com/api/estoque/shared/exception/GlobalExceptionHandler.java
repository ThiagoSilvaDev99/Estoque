package com.api.estoque.shared.exception;

import com.api.estoque.shared.dto.StandardErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({ResourceNotFoundException.class})
    public ResponseEntity<StandardErrorDTO> handleResourceNotFound(RuntimeException ex, HttpServletRequest request){
        HttpStatus status = HttpStatus.NOT_FOUND;

        StandardErrorDTO error = new StandardErrorDTO(
                Instant.now(),
                status.value(),
                "Resource not found",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler({ResourceAlreadyExistsException.class})
    public ResponseEntity<StandardErrorDTO> handleConflict(RuntimeException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;

        StandardErrorDTO error = new StandardErrorDTO(
                Instant.now(),
                status.value(),
                "Resource conflict",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler({BusinessValidationException.class})
    public ResponseEntity<StandardErrorDTO> handleBadRequest(RuntimeException ex, HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        StandardErrorDTO error = new StandardErrorDTO(
                Instant.now(),
                status.value(),
                "Business validation error",
                ex.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity.status(status).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<StandardErrorDTO> handleValidationErrors(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        HttpStatus status = HttpStatus.BAD_REQUEST;

        Map<String, String> fieldErrors = new HashMap<>();
        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.putIfAbsent(error.getField(), error.getDefaultMessage());
        }

        StandardErrorDTO errorDTO = new StandardErrorDTO(
                Instant.now(),
                status.value(),
                "Validation Error",
                "Erro de validação nos campos informados",
                request.getRequestURI(),
                fieldErrors
        );

        return ResponseEntity.status(status).body(errorDTO);
    }
}
