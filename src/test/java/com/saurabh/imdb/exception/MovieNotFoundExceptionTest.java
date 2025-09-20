package com.saurabh.imdb.exception;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MovieNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        // Given
        String message = "Movie not found";

        // When
        MovieNotFoundException exception = new MovieNotFoundException(message);

        // Then
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithNullMessage() {
        // When
        MovieNotFoundException exception = new MovieNotFoundException(null);

        // Then
        assertNotNull(exception);
        assertNull(exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithEmptyMessage() {
        // Given
        String message = "";

        // When
        MovieNotFoundException exception = new MovieNotFoundException(message);

        // Then
        assertNotNull(exception);
        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testInheritance() {
        // When
        MovieNotFoundException exception = new MovieNotFoundException("Test message");

        // Then
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testSerialVersionUID() {
        // Given
        MovieNotFoundException exception = new MovieNotFoundException("Test");

        // When & Then
        try {
            var field = exception.getClass().getDeclaredField("serialVersionUID");
            field.setAccessible(true);
            long serialVersionUID = field.getLong(null);
            assertEquals(1L, serialVersionUID);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            fail("Should be able to access serialVersionUID field: " + e.getMessage());
        }
    }

    @Test
    void testExceptionChaining() {
        // Given
        String message = "Movie not found";
        RuntimeException cause = new RuntimeException("Database error");

        // When
        MovieNotFoundException exception = new MovieNotFoundException(message);
        exception.initCause(cause);

        // Then
        assertEquals(message, exception.getMessage());
        assertEquals(cause, exception.getCause());
    }

    @Test
    void testMultipleInstances() {
        // Given
        String message1 = "Movie 1 not found";
        String message2 = "Movie 2 not found";

        // When
        MovieNotFoundException exception1 = new MovieNotFoundException(message1);
        MovieNotFoundException exception2 = new MovieNotFoundException(message2);

        // Then
        assertNotEquals(exception1, exception2);
        assertNotEquals(exception1.getMessage(), exception2.getMessage());
    }
}
