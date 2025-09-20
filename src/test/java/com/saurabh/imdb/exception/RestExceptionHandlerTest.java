package com.saurabh.imdb.exception;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@ExtendWith(MockitoExtension.class)
class RestExceptionHandlerTest {

    @InjectMocks
    private RestExceptionHandler restExceptionHandler;

    private MovieNotFoundException movieNotFoundException;

    @BeforeEach
    void setUp() {
        movieNotFoundException = new MovieNotFoundException("Movie not found");
    }

    @Test
    void testHandleNotFound_Success() {
        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(movieNotFoundException);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        
        // Verify the response body is a Map with the correct message
        assertTrue(response.getBody() instanceof Map);
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals("Movie not found", body.get("message"));
    }

    @Test
    void testHandleNotFound_WithNullMessage() {
        // Given
        MovieNotFoundException exceptionWithNullMessage = new MovieNotFoundException(null);

        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(exceptionWithNullMessage);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals("Movie not found", body.get("message"));
    }

    @Test
    void testHandleNotFound_WithEmptyMessage() {
        // Given
        MovieNotFoundException exceptionWithEmptyMessage = new MovieNotFoundException("");

        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(exceptionWithEmptyMessage);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals("", body.get("message"));
    }

    @Test
    void testHandleNotFound_WithLongMessage() {
        // Given
        String longMessage = "This is a very long error message that contains multiple words and should be handled properly by the exception handler";
        MovieNotFoundException exceptionWithLongMessage = new MovieNotFoundException(longMessage);

        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(exceptionWithLongMessage);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals(longMessage, body.get("message"));
    }

    @Test
    void testHandleNotFound_WithSpecialCharacters() {
        // Given
        String messageWithSpecialChars = "Movie 'The Matrix' (ID: 123) not found! @#$%^&*()";
        MovieNotFoundException exceptionWithSpecialChars = new MovieNotFoundException(messageWithSpecialChars);

        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(exceptionWithSpecialChars);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals(messageWithSpecialChars, body.get("message"));
    }

    @Test
    void testHandleNotFound_ResponseHeaders() {
        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(movieNotFoundException);

        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getHeaders());
        // The response should have appropriate content type headers set by Spring
    }

    @Test
    void testHandleNotFound_MultipleCalls() {
        // Given
        MovieNotFoundException exception1 = new MovieNotFoundException("First exception");
        MovieNotFoundException exception2 = new MovieNotFoundException("Second exception");

        // When
        ResponseEntity<?> response1 = restExceptionHandler.handleNotFound(exception1);
        ResponseEntity<?> response2 = restExceptionHandler.handleNotFound(exception2);

        // Then
        assertNotNull(response1);
        assertNotNull(response2);
        assertEquals(HttpStatus.NOT_FOUND, response1.getStatusCode());
        assertEquals(HttpStatus.NOT_FOUND, response2.getStatusCode());
        
        @SuppressWarnings("unchecked")
        Map<String, String> body1 = (Map<String, String>) response1.getBody();
        @SuppressWarnings("unchecked")
        Map<String, String> body2 = (Map<String, String>) response2.getBody();
        
        assertEquals("First exception", body1.get("message"));
        assertEquals("Second exception", body2.get("message"));
    }

    @Test
    void testHandleNotFound_ResponseBodyStructure() {
        // When
        ResponseEntity<?> response = restExceptionHandler.handleNotFound(movieNotFoundException);

        // Then
        assertNotNull(response.getBody());
        assertTrue(response.getBody() instanceof Map);
        
        @SuppressWarnings("unchecked")
        Map<String, String> body = (Map<String, String>) response.getBody();
        assertEquals(1, body.size());
        assertTrue(body.containsKey("message"));
        assertEquals("Movie not found", body.get("message"));
    }
}
