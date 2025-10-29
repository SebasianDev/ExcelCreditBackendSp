package com.example.excelTask.web.error;
import com.example.excelTask.domain.exception.*;
import com.example.excelTask.web.dto.error.ApiError;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	 @ExceptionHandler(TaskNotFoundException.class)
	    public ResponseEntity<ApiError> handleNotFound(TaskNotFoundException ex, HttpServletRequest req) {
	        var body = new ApiError(
	            Instant.now(),
	            HttpStatus.NOT_FOUND.value(),
	            ex.code(),
	            ex.getMessage(),
	            req.getRequestURI(),
	            Map.of()
	        );
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	    }

	    @ExceptionHandler(TaskAlreadyDoneException.class)
	    public ResponseEntity<ApiError> handleBusinessRule(TaskAlreadyDoneException ex, HttpServletRequest req) {
	        var body = new ApiError(
	            Instant.now(),
	            HttpStatus.UNPROCESSABLE_ENTITY.value(), // 422
	            ex.code(),
	            ex.getMessage(),
	            req.getRequestURI(),
	            Map.of()
	        );
	        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(body);
	    }
	    
	    @ExceptionHandler(org.springframework.web.bind.MethodArgumentNotValidException.class)
	    public ResponseEntity<ApiError> handleValidationErrors(org.springframework.web.bind.MethodArgumentNotValidException ex, HttpServletRequest req) {
	        var fieldErrors = ex.getBindingResult().getFieldErrors().stream()
	            .collect(java.util.stream.Collectors.toMap(
	                fe -> fe.getField(),
	                fe -> fe.getDefaultMessage()
	            ));

	        var body = new ApiError(
	            Instant.now(),
	            HttpStatus.BAD_REQUEST.value(),
	            "VALIDATION_ERROR",
	            "Invalid request data",
	            req.getRequestURI(),
	            Map.of("errors", fieldErrors)
	        );

	        return ResponseEntity.badRequest().body(body);
	    }
	    
	    @ExceptionHandler(Exception.class)
	    public ResponseEntity<ApiError> handleUnexpected(Exception ex, HttpServletRequest req) {
	        var body = new ApiError(
	            Instant.now(),
	            HttpStatus.INTERNAL_SERVER_ERROR.value(),
	            "INTERNAL_ERROR",
	            ex.getMessage(),
	            req.getRequestURI(),
	            Map.of()
	        );
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
	    }
}
