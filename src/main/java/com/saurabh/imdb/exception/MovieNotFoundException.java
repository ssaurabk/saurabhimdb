package com.saurabh.imdb.exception;

/**
 * Exception thrown when a Movie resource cannot be found.
 */
public class MovieNotFoundException extends RuntimeException {
	
	private static final long serialVersionUID = 1L;

	/**
	 * Creates the exception with a descriptive message.
	 * @param message explanation of the missing resource
	 */
	public MovieNotFoundException(String message) {
		super(message);
	}
}
