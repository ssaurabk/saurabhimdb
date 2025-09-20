package com.saurabh.imdb.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.exception.MovieNotFoundException;
import com.saurabh.imdb.repository.ActorRepository;
import com.saurabh.imdb.repository.MovieRepository;

@ExtendWith(MockitoExtension.class)
class MovieServiceTest {

    @Mock
    private MovieRepository movieRepository;

    @Mock
    private ActorRepository actorRepository;

    @InjectMocks
    private MovieService movieService;

    private Movie testMovie;
    private Movie savedMovie;
    private Actor savedActor;

    @BeforeEach
    void setUp() {
        testMovie = new Movie("The Matrix", 1999);
        savedMovie = new Movie("The Matrix", 1999);
        savedMovie.setId(1L);
        
        savedActor = new Actor("Keanu Reeves", 1964);
        savedActor.setId(1L);
    }

    @Test
    void testGetMovieById_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));

        // When
        Movie result = movieService.getMovieById(1L);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("The Matrix", result.getTitle());
        assertEquals(1999, result.getReleaseYear());
        verify(movieRepository).findById(1L);
    }

    @Test
    void testGetMovieById_NotFound() {
        // Given
        when(movieRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        MovieNotFoundException exception = assertThrows(MovieNotFoundException.class, 
            () -> movieService.getMovieById(999L));
        
        assertEquals("movie not found!!", exception.getMessage());
        verify(movieRepository).findById(999L);
    }

    @Test
    void testCreateMovie_Success() {
        // Given
        when(movieRepository.save(any(Movie.class))).thenReturn(savedMovie);

        // When
        Movie result = movieService.createMovie(testMovie);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("The Matrix", result.getTitle());
        assertEquals(1999, result.getReleaseYear());
        verify(movieRepository).save(testMovie);
    }

    @Test
    void testUpdateMovie_Success() {
        // Given
        Movie updatedData = new Movie("The Matrix Reloaded", 2003);
        Movie existingMovie = new Movie("The Matrix", 1999);
        existingMovie.setId(1L);
        
        when(movieRepository.findById(1L)).thenReturn(Optional.of(existingMovie));
        when(movieRepository.save(any(Movie.class))).thenReturn(existingMovie);

        // When
        Movie result = movieService.updateMovie(1L, updatedData);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("The Matrix Reloaded", result.getTitle());
        assertEquals(2003, result.getReleaseYear());
        verify(movieRepository).findById(1L);
        verify(movieRepository).save(existingMovie);
    }

    @Test
    void testUpdateMovie_NotFound() {
        // Given
        Movie updatedData = new Movie("The Matrix Reloaded", 2003);
        when(movieRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        MovieNotFoundException exception = assertThrows(MovieNotFoundException.class, 
            () -> movieService.updateMovie(999L, updatedData));
        
        assertEquals("movie not found!!", exception.getMessage());
        verify(movieRepository).findById(999L);
        verify(movieRepository, never()).save(any(Movie.class));
    }

    @Test
    void testDelete_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        doNothing().when(movieRepository).delete(any(Movie.class));

        // When
        movieService.delete(1L);

        // Then
        verify(movieRepository).findById(1L);
        verify(movieRepository).delete(savedMovie);
    }

    @Test
    void testDelete_NotFound() {
        // Given
        when(movieRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        MovieNotFoundException exception = assertThrows(MovieNotFoundException.class, 
            () -> movieService.delete(999L));
        
        assertEquals("movie not found!!", exception.getMessage());
        verify(movieRepository).findById(999L);
        verify(movieRepository, never()).delete(any(Movie.class));
    }

    @Test
    void testSearch_ByTitleAndYear() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear("Matrix", 1999))
            .thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(1999, "Matrix");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findByTitleContainingIgnoreCaseAndReleaseYear("Matrix", 1999);
    }

    @Test
    void testSearch_ByYearOnly() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findByReleaseYear(1999)).thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(1999, null);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findByReleaseYear(1999);
        verify(movieRepository, never()).findByTitleContainingIgnoreCase(anyString());
        verify(movieRepository, never()).findByTitleContainingIgnoreCaseAndReleaseYear(anyString(), anyInt());
    }

    @Test
    void testSearch_ByTitleOnly() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findByTitleContainingIgnoreCase("Matrix")).thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(null, "Matrix");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findByTitleContainingIgnoreCase("Matrix");
        verify(movieRepository, never()).findByReleaseYear(anyInt());
        verify(movieRepository, never()).findByTitleContainingIgnoreCaseAndReleaseYear(anyString(), anyInt());
    }

    @Test
    void testSearch_ByTitleOnly_EmptyTitle() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findAll()).thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(null, "");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findAll();
        verify(movieRepository, never()).findByTitleContainingIgnoreCase(anyString());
        verify(movieRepository, never()).findByReleaseYear(anyInt());
        verify(movieRepository, never()).findByTitleContainingIgnoreCaseAndReleaseYear(anyString(), anyInt());
    }

    @Test
    void testSearch_NoFilters() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findAll()).thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(null, null);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findAll();
        verify(movieRepository, never()).findByTitleContainingIgnoreCase(anyString());
        verify(movieRepository, never()).findByReleaseYear(anyInt());
        verify(movieRepository, never()).findByTitleContainingIgnoreCaseAndReleaseYear(anyString(), anyInt());
    }

    @Test
    void testSearch_EmptyTitle() {
        // Given
        List<Movie> expectedMovies = Arrays.asList(savedMovie);
        when(movieRepository.findAll()).thenReturn(expectedMovies);

        // When
        List<Movie> result = movieService.search(null, "   ");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findAll();
        verify(movieRepository, never()).findByTitleContainingIgnoreCase(anyString());
        verify(movieRepository, never()).findByReleaseYear(anyInt());
        verify(movieRepository, never()).findByTitleContainingIgnoreCaseAndReleaseYear(anyString(), anyInt());
    }

    @Test
    void testAddActorToMovie_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        when(actorRepository.findById(1L)).thenReturn(Optional.of(savedActor));
        when(movieRepository.save(any(Movie.class))).thenReturn(savedMovie);

        // When
        Movie result = movieService.addActorToMovie(1L, 1L);

        // Then
        assertNotNull(result);
        verify(movieRepository).findById(1L);
        verify(actorRepository).findById(1L);
        verify(movieRepository).save(savedMovie);
    }

    @Test
    void testAddActorToMovie_ActorNotFound() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        when(actorRepository.findById(1L)).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, 
            () -> movieService.addActorToMovie(1L, 1L));
        
        assertTrue(exception.getMessage().contains("Actor not found"));
        verify(movieRepository).findById(1L);
        verify(actorRepository).findById(1L);
        verify(movieRepository, never()).save(any(Movie.class));
    }

    @Test
    void testRemoveActorFromMovie_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        when(movieRepository.save(any(Movie.class))).thenReturn(savedMovie);

        // When
        Movie result = movieService.removeActorFromMovie(1L, 1L);

        // Then
        assertNotNull(result);
        verify(movieRepository).findById(1L);
        verify(movieRepository).save(savedMovie);
    }

    @Test
    void testAddActorToMovieByName_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        when(actorRepository.findByName("Keanu Reeves")).thenReturn(Optional.of(savedActor));
        when(movieRepository.save(any(Movie.class))).thenReturn(savedMovie);

        // When
        Movie result = movieService.addActorToMovieByName(1L, "Keanu Reeves");

        // Then
        assertNotNull(result);
        verify(movieRepository).findById(1L);
        verify(actorRepository).findByName("Keanu Reeves");
        verify(movieRepository).save(savedMovie);
    }

    @Test
    void testRemoveActorFromMovieByName_Success() {
        // Given
        when(movieRepository.findById(1L)).thenReturn(Optional.of(savedMovie));
        when(actorRepository.findByName("Keanu Reeves")).thenReturn(Optional.of(savedActor));
        when(movieRepository.save(any(Movie.class))).thenReturn(savedMovie);

        // When
        Movie result = movieService.removeActorFromMovieByName(1L, "Keanu Reeves");

        // Then
        assertNotNull(result);
        verify(movieRepository).findById(1L);
        verify(actorRepository).findByName("Keanu Reeves");
        verify(movieRepository).save(savedMovie);
    }

    @Test
    void testSearchByActor_Success() {
        // Given
        List<Movie> mockResults = Arrays.asList(savedMovie);
        when(movieRepository.findMoviesByActorName("Keanu Reeves")).thenReturn(mockResults);

        // When
        List<Movie> result = movieService.searchByActor("Keanu Reeves");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findMoviesByActorName("Keanu Reeves");
    }

    @Test
    void testSearchByAllActors_Success() {
        // Given
        List<Long> actorIds = Arrays.asList(1L, 2L);
        List<Movie> mockResults = Arrays.asList(savedMovie);
        when(movieRepository.findMoviesByAllActors(actorIds, 2L)).thenReturn(mockResults);

        // When
        List<Movie> result = movieService.searchByAllActors(actorIds);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(movieRepository).findMoviesByAllActors(actorIds, 2L);
    }

    @Test
    void testSearchByAllActors_EmptyList() {
        // When
        List<Movie> result = movieService.searchByAllActors(Arrays.asList());

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(movieRepository, never()).findMoviesByAllActors(any(), anyLong());
    }

    @Test
    void testSearchByAllActors_NullList() {
        // When
        List<Movie> result = movieService.searchByAllActors(null);

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(movieRepository, never()).findMoviesByAllActors(any(), anyLong());
    }

    @Test
    void testSearchByAllActorsByName_Success() {
        // Given
        List<String> actorNames = Arrays.asList("Keanu Reeves", "Laurence Fishburne");
        Actor actor2 = new Actor("Laurence Fishburne", 1961);
        actor2.setId(2L);
        
        when(actorRepository.findByName("Keanu Reeves")).thenReturn(Optional.of(savedActor));
        when(actorRepository.findByName("Laurence Fishburne")).thenReturn(Optional.of(actor2));
        
        List<Long> actorIds = Arrays.asList(1L, 2L);
        List<Movie> mockResults = Arrays.asList(savedMovie);
        when(movieRepository.findMoviesByAllActors(actorIds, 2L)).thenReturn(mockResults);

        // When
        List<Movie> result = movieService.searchByAllActorsByName(actorNames);

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedMovie, result.get(0));
        verify(actorRepository).findByName("Keanu Reeves");
        verify(actorRepository).findByName("Laurence Fishburne");
        verify(movieRepository).findMoviesByAllActors(actorIds, 2L);
    }

    @Test
    void testSearchByAllActorsByName_ActorNotFound() {
        // Given
        List<String> actorNames = Arrays.asList("Keanu Reeves", "NonExistent Actor");
        when(actorRepository.findByName("Keanu Reeves")).thenReturn(Optional.of(savedActor));
        when(actorRepository.findByName("NonExistent Actor")).thenReturn(Optional.empty());

        // When & Then
        RuntimeException exception = assertThrows(RuntimeException.class, 
            () -> movieService.searchByAllActorsByName(actorNames));
        
        assertTrue(exception.getMessage().contains("One or more actors not found"));
        verify(actorRepository).findByName("Keanu Reeves");
        verify(actorRepository).findByName("NonExistent Actor");
        verify(movieRepository, never()).findMoviesByAllActors(any(), anyLong());
    }
}
