package com.saurabh.imdb.exception;

/** Exception thrown when a User resource cannot be found. */
public class UserNotFoundException extends RuntimeException {
    
    /** Creates the exception with a message. */
    public UserNotFoundException(String message) {
        super(message);
    }
    
    /** Creates the exception with a message and underlying cause. */
    public UserNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}
