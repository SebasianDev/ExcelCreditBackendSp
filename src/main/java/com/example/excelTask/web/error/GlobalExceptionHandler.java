package com.example.excelTask.web.error;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler {
	  @ExceptionHandler(IllegalArgumentException.class)
	    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException ex) {
	        Map<String, Object> body = new HashMap<>();
	        body.put("timestamp", Instant.now());
	        body.put("error", "Not Found");
	        body.put("message", ex.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(body);
	    }

	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {
	        Map<String, Object> body = new HashMap<>();
	        body.put("timestamp", Instant.now());
	        body.put("error", "Validation Failed");

	        Map<String, String> details = new HashMap<>();
	        for (var err : ex.getBindingResult().getAllErrors()) {
	            String field = err instanceof FieldError fe ? fe.getField() : err.getObjectName();
	            details.put(field, err.getDefaultMessage());
	        }
	        body.put("details", details);

	        return ResponseEntity.badRequest().body(body);
	    }
}
