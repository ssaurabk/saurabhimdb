package com.saurabh.imdb.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


class MovieTest {

    private Movie movie;
    private Movie anotherMovie;
    private Actor actor1;
    private Actor actor2;

    @BeforeEach
    void setUp() {
        movie = new Movie("The Matrix", 1999);
        anotherMovie = new Movie("Inception", 2010);
        
        actor1 = new Actor("Keanu Reeves", 1964);
        actor1.setId(1L);
        actor2 = new Actor("Laurence Fishburne", 1961);
        actor2.setId(2L);
    }

    @Test
    void testDefaultConstructor() {
        Movie defaultMovie = new Movie();
        assertNotNull(defaultMovie);
        assertNull(defaultMovie.getId());
        assertNull(defaultMovie.getTitle());
        assertNull(defaultMovie.getReleaseYear());
    }

    @Test
    void testParameterizedConstructor() {
        Movie newMovie = new Movie("Avatar", 2009);
        assertNotNull(newMovie);
        assertNull(newMovie.getId()); // ID should be null before persistence
        assertEquals("Avatar", newMovie.getTitle());
        assertEquals(2009, newMovie.getReleaseYear());
    }

    @Test
    void testGettersAndSetters() {
        Movie testMovie = new Movie();
        
        // Test setters and getters
        testMovie.setTitle("Interstellar");
        testMovie.setReleaseYear(2014);
        testMovie.setId(1L);
        
        assertEquals("Interstellar", testMovie.getTitle());
        assertEquals(2014, testMovie.getReleaseYear());
        assertEquals(1L, testMovie.getId());
    }

    @Test
    void testEqualsWithSameObject() {
        assertTrue(movie.equals(movie));
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(movie.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        String notAMovie = "Not a movie";
        assertFalse(movie.equals(notAMovie));
    }

    @Test
    void testEqualsWithSameValues() {
        Movie sameMovie = new Movie("The Matrix", 1999);
        sameMovie.setId(movie.getId());
        
        assertEquals(movie, sameMovie);
    }

    @Test
    void testEqualsWithDifferentValues() {
        assertNotEquals(movie, anotherMovie);
    }

    @Test
    void testEqualsWithNullId() {
        Movie movie1 = new Movie("Test", 2020);
        Movie movie2 = new Movie("Test", 2020);
        
        // Both have null IDs, should be equal
        assertEquals(movie1, movie2);
    }

    @Test
    void testEqualsWithDifferentIds() {
        Movie movie1 = new Movie("Test", 2020);
        Movie movie2 = new Movie("Test", 2020);
        
        movie1.setId(1L);
        movie2.setId(2L);
        
        assertNotEquals(movie1, movie2);
    }

    @Test
    void testHashCodeConsistency() {
        int hash1 = movie.hashCode();
        int hash2 = movie.hashCode();
        
        assertEquals(hash1, hash2);
    }

    @Test
    void testHashCodeWithSameValues() {
        Movie sameMovie = new Movie("The Matrix", 1999);
        sameMovie.setId(movie.getId());
        
        assertEquals(movie.hashCode(), sameMovie.hashCode());
    }

    @Test
    void testHashCodeWithDifferentValues() {
        assertNotEquals(movie.hashCode(), anotherMovie.hashCode());
    }

    @Test
    void testToString() {
        String movieString = movie.toString();
        assertNotNull(movieString);
        assertTrue(movieString.contains("Movie"));
    }

    @Test
    void testEqualsWithNullFields() {
        Movie movieWithNullTitle = new Movie(null, 1999);
        Movie movieWithNullYear = new Movie("Test", null);
        
        assertNotEquals(movie, movieWithNullTitle);
        assertNotEquals(movie, movieWithNullYear);
        assertNotEquals(movieWithNullTitle, movieWithNullYear);
    }

    @Test
    void testHashCodeWithNullFields() {
        Movie movieWithNullTitle = new Movie(null, 1999);
        Movie movieWithNullYear = new Movie("Test", null);
        
        // Hash codes should still be consistent
        assertEquals(movieWithNullTitle.hashCode(), movieWithNullTitle.hashCode());
        assertEquals(movieWithNullYear.hashCode(), movieWithNullYear.hashCode());
    }

    @Test
    void testGetActors_InitialEmpty() {
        // When
        List<Actor> actors = movie.getActors();

        // Then
        assertNotNull(actors);
        assertTrue(actors.isEmpty());
    }

    @Test
    void testSetActors() {
        // Given
        List<Actor> actors = Arrays.asList(actor1, actor2);

        // When
        movie.setActors(actors);

        // Then
        assertEquals(2, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
        assertTrue(movie.getActors().contains(actor2));
    }

    @Test
    void testAddActor_Success() {
        // When
        movie.addActor(actor1);

        // Then
        assertEquals(1, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testAddActor_Duplicate() {
        // Given
        movie.addActor(actor1);

        // When
        movie.addActor(actor1); // Try to add the same actor again

        // Then
        assertEquals(1, movie.getActors().size()); // Should still be 1
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testAddActor_Null() {
        // When
        movie.addActor(null);

        // Then
        assertTrue(movie.getActors().isEmpty());
    }

    @Test
    void testRemoveActor_Success() {
        // Given
        movie.addActor(actor1);
        movie.addActor(actor2);

        // When
        movie.removeActor(actor1);

        // Then
        assertEquals(1, movie.getActors().size());
        assertFalse(movie.getActors().contains(actor1));
        assertTrue(movie.getActors().contains(actor2));
    }

    @Test
    void testRemoveActor_NotPresent() {
        // Given
        movie.addActor(actor1);

        // When
        movie.removeActor(actor2); // Try to remove actor not in the list

        // Then
        assertEquals(1, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testRemoveActor_Null() {
        // Given
        movie.addActor(actor1);

        // When
        movie.removeActor(null);

        // Then
        assertEquals(1, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testRemoveActorById_Success() {
        // Given
        movie.addActor(actor1);
        movie.addActor(actor2);

        // When
        movie.removeActorById(1L);

        // Then
        assertEquals(1, movie.getActors().size());
        assertFalse(movie.getActors().contains(actor1));
        assertTrue(movie.getActors().contains(actor2));
    }

    @Test
    void testRemoveActorById_NotPresent() {
        // Given
        movie.addActor(actor1);

        // When
        movie.removeActorById(999L); // Try to remove actor with ID not in the list

        // Then
        assertEquals(1, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testRemoveActorById_NullId() {
        // Given
        movie.addActor(actor1);

        // When
        movie.removeActorById(null);

        // Then
        assertEquals(1, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
    }

    @Test
    void testMultipleActors() {
        // Given
        Actor actor3 = new Actor("Carrie-Anne Moss", 1967);
        actor3.setId(3L);

        // When
        movie.addActor(actor1);
        movie.addActor(actor2);
        movie.addActor(actor3);

        // Then
        assertEquals(3, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
        assertTrue(movie.getActors().contains(actor2));
        assertTrue(movie.getActors().contains(actor3));
    }

    @Test
    void testActorsListIsMutable() {
        // Given
        movie.addActor(actor1);
        List<Actor> actors = movie.getActors();

        // When
        actors.add(actor2);

        // Then
        assertEquals(2, movie.getActors().size());
        assertTrue(movie.getActors().contains(actor1));
        assertTrue(movie.getActors().contains(actor2));
    }
}
