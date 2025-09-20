package com.saurabh.imdb.exception;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * Global exception handler for REST controllers. Provides centralized
 * error handling and consistent error response format.
 */
@ControllerAdvice
public class RestExceptionHandler {

	/**
	 * Handles MovieNotFoundException by returning a 404 Not Found response.
	 * @param ex the MovieNotFoundException that was thrown
	 * @return ResponseEntity with 404 status and error message
	 */
	@ExceptionHandler(MovieNotFoundException.class)
	public ResponseEntity<?> handleNotFound(MovieNotFoundException ex) {
		String message = ex.getMessage();
		if (message == null) {
			message = "Movie not found";
		}
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", message));
	}

}
