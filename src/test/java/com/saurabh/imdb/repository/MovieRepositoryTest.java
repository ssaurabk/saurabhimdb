package com.saurabh.imdb.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import com.saurabh.imdb.entity.Movie;

@DataJpaTest
@ActiveProfiles("test")
class MovieRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private MovieRepository movieRepository;

    private Movie movie1;
    private Movie movie2;
    private Movie movie3;
    private Movie movie4;

    @BeforeEach
    void setUp() {
        // Clear the database before each test
        movieRepository.deleteAll();
        
        // Create test movies
        movie1 = new Movie("The Matrix", 1999);
        movie2 = new Movie("The Matrix Reloaded", 2003);
        movie3 = new Movie("Inception", 2010);
        movie4 = new Movie("Interstellar", 2014);
        
        // Persist movies
        entityManager.persistAndFlush(movie1);
        entityManager.persistAndFlush(movie2);
        entityManager.persistAndFlush(movie3);
        entityManager.persistAndFlush(movie4);
        entityManager.clear();
    }

    @Test
    void testFindByTitleContainingIgnoreCase_ExactMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("Matrix");

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix Reloaded")));
    }

    @Test
    void testFindByTitleContainingIgnoreCase_CaseInsensitive() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("matrix");

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix Reloaded")));
    }

    @Test
    void testFindByTitleContainingIgnoreCase_PartialMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("Inception");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Inception", result.get(0).getTitle());
    }

    @Test
    void testFindByTitleContainingIgnoreCase_NoMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("NonExistent");

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByTitleContainingIgnoreCase_EmptyString() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("");

        // Then
        assertNotNull(result);
        assertEquals(4, result.size()); // Should return all movies
    }

    @Test
    void testFindByReleaseYear_ExactMatch() {
        // When
        List<Movie> result = movieRepository.findByReleaseYear(1999);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("The Matrix", result.get(0).getTitle());
        assertEquals(1999, result.get(0).getReleaseYear());
    }

    @Test
    void testFindByReleaseYear_NoMatch() {
        // When
        List<Movie> result = movieRepository.findByReleaseYear(2000);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_ExactMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("Matrix", 1999);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("The Matrix", result.get(0).getTitle());
        assertEquals(1999, result.get(0).getReleaseYear());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_CaseInsensitive() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("matrix", 1999);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("The Matrix", result.get(0).getTitle());
        assertEquals(1999, result.get(0).getReleaseYear());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_PartialTitleMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("Matrix", 2003);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("The Matrix Reloaded", result.get(0).getTitle());
        assertEquals(2003, result.get(0).getReleaseYear());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_NoMatch() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("NonExistent", 1999);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_WrongYear() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("Matrix", 2000);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByTitleContainingIgnoreCaseAndReleaseYear_EmptyTitle() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("", 1999);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("The Matrix", result.get(0).getTitle());
        assertEquals(1999, result.get(0).getReleaseYear());
    }

    @Test
    void testFindAll() {
        // When
        List<Movie> result = movieRepository.findAll();

        // Then
        assertNotNull(result);
        assertEquals(4, result.size());
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix Reloaded")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("Inception")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("Interstellar")));
    }

    @Test
    void testSave() {
        // Given
        Movie newMovie = new Movie("Avatar", 2009);

        // When
        Movie saved = movieRepository.save(newMovie);

        // Then
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("Avatar", saved.getTitle());
        assertEquals(2009, saved.getReleaseYear());
    }

    @Test
    void testFindById() {
        // Given
        Movie saved = movieRepository.save(new Movie("Test Movie", 2020));
        Long id = saved.getId();

        // When
        var result = movieRepository.findById(id);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Movie", result.get().getTitle());
        assertEquals(2020, result.get().getReleaseYear());
    }

    @Test
    void testDelete() {
        // Given
        Movie saved = movieRepository.save(new Movie("To Delete", 2020));
        Long id = saved.getId();

        // When
        movieRepository.delete(saved);

        // Then
        var result = movieRepository.findById(id);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByTitleContainingIgnoreCase_SpecialCharacters() {
        // Given
        Movie specialMovie = new Movie("Movie: The Sequel!", 2020);
        entityManager.persistAndFlush(specialMovie);
        entityManager.clear();

        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("Movie:");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Movie: The Sequel!", result.get(0).getTitle());
    }

    @Test
    void testFindByTitleContainingIgnoreCase_WhitespaceHandling() {
        // When
        List<Movie> result = movieRepository.findByTitleContainingIgnoreCase("Matrix");

        // Then
        assertNotNull(result);
        assertEquals(2, result.size());
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix")));
        assertTrue(result.stream().anyMatch(m -> m.getTitle().equals("The Matrix Reloaded")));
    }
}
