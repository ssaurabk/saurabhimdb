package com.saurabh.imdb.controller;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.exception.MovieNotFoundException;
import com.saurabh.imdb.service.MovieService;

@WebMvcTest(MovieController.class)
class MovieControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private MovieService movieService;

    @Autowired
    private ObjectMapper objectMapper;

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
    void testGetById_Success() throws Exception {
        // Given
        when(movieService.getMovieById(1L)).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).getMovieById(1L);
    }

    @Test
    void testGetById_NotFound() throws Exception {
        // Given
        when(movieService.getMovieById(999L))
                .thenThrow(new MovieNotFoundException("movie not found!!"));

        // When & Then
        mockMvc.perform(get("/api/movies/v1/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("movie not found!!"));

        verify(movieService).getMovieById(999L);
    }

    @Test
    void testCreate_Success() throws Exception {
        // Given
        when(movieService.createMovie(any(Movie.class))).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(post("/api/movies/v1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testMovie)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).createMovie(any(Movie.class));
    }

    @Test
    void testCreate_InvalidInput() throws Exception {
        // Given - Movie with null title
        Movie invalidMovie = new Movie(null, 1999);
        when(movieService.createMovie(any(Movie.class))).thenReturn(invalidMovie);

        // When & Then
        mockMvc.perform(post("/api/movies/v1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(invalidMovie)))
                .andExpect(status().isCreated());

        verify(movieService).createMovie(any(Movie.class));
    }

    @Test
    void testUpdate_Success() throws Exception {
        // Given
        Movie updatedMovie = new Movie("The Matrix Reloaded", 2003);
        updatedMovie.setId(1L);
        when(movieService.updateMovie(eq(1L), any(Movie.class))).thenReturn(updatedMovie);

        // When & Then
        mockMvc.perform(put("/api/movies/v1/{id}", 1L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedMovie)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix Reloaded"))
                .andExpect(jsonPath("$.releaseYear").value(2003));

        verify(movieService).updateMovie(eq(1L), any(Movie.class));
    }

    @Test
    void testUpdate_NotFound() throws Exception {
        // Given
        when(movieService.updateMovie(eq(999L), any(Movie.class)))
                .thenThrow(new MovieNotFoundException("movie not found!!"));

        // When & Then
        mockMvc.perform(put("/api/movies/v1/{id}", 999L)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testMovie)))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("movie not found!!"));

        verify(movieService).updateMovie(eq(999L), any(Movie.class));
    }

    @Test
    void testDelete_Success() throws Exception {
        // Given
        doNothing().when(movieService).delete(1L);

        // When & Then
        mockMvc.perform(delete("/api/movies/v1/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(movieService).delete(1L);
    }

    @Test
    void testDelete_NotFound() throws Exception {
        // Given
        doThrow(new MovieNotFoundException("movie not found!!"))
                .when(movieService).delete(999L);

        // When & Then
        mockMvc.perform(delete("/api/movies/v1/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.message").value("movie not found!!"));

        verify(movieService).delete(999L);
    }

    @Test
    void testSearch_ByTitleAndYear() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.search(1999, "Matrix")).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search")
                .param("title", "Matrix")
                .param("releaseYear", "1999"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).search(1999, "Matrix");
    }

    @Test
    void testSearch_ByTitleOnly() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.search(null, "Matrix")).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search")
                .param("title", "Matrix"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).search(null, "Matrix");
    }

    @Test
    void testSearch_ByYearOnly() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.search(1999, null)).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search")
                .param("releaseYear", "1999"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).search(1999, null);
    }

    @Test
    void testSearch_NoParameters() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.search(null, null)).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).search(null, null);
    }

    @Test
    void testSearch_EmptyResults() throws Exception {
        // Given
        List<Movie> emptyList = Arrays.asList();
        when(movieService.search(1999, "NonExistent")).thenReturn(emptyList);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search")
                .param("title", "NonExistent")
                .param("releaseYear", "1999"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());

        verify(movieService).search(1999, "NonExistent");
    }

    @Test
    void testAddActorToMovie_Success() throws Exception {
        // Given
        when(movieService.addActorToMovie(1L, 1L)).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(post("/api/movies/v1/{movieId}/actors/{actorId}", 1L, 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).addActorToMovie(1L, 1L);
    }

    @Test
    void testRemoveActorFromMovie_Success() throws Exception {
        // Given
        when(movieService.removeActorFromMovie(1L, 1L)).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(delete("/api/movies/v1/{movieId}/actors/{actorId}", 1L, 1L))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).removeActorFromMovie(1L, 1L);
    }

    @Test
    void testAddActorToMovieByName_Success() throws Exception {
        // Given
        when(movieService.addActorToMovieByName(1L, "Keanu Reeves")).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(post("/api/movies/v1/{movieId}/actors/by-name/{actorName}", 1L, "Keanu Reeves"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).addActorToMovieByName(1L, "Keanu Reeves");
    }

    @Test
    void testRemoveActorFromMovieByName_Success() throws Exception {
        // Given
        when(movieService.removeActorFromMovieByName(1L, "Keanu Reeves")).thenReturn(savedMovie);

        // When & Then
        mockMvc.perform(delete("/api/movies/v1/{movieId}/actors/by-name/{actorName}", 1L, "Keanu Reeves"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("The Matrix"))
                .andExpect(jsonPath("$.releaseYear").value(1999));

        verify(movieService).removeActorFromMovieByName(1L, "Keanu Reeves");
    }

    @Test
    void testSearchByActor_Success() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.searchByActor("Keanu Reeves")).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search/by-actor")
                .param("actorName", "Keanu Reeves"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).searchByActor("Keanu Reeves");
    }

    @Test
    void testSearchByAllActors_Success() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.searchByAllActors(Arrays.asList(1L, 2L))).thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search/by-all-actors")
                .param("actorIds", "1", "2"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).searchByAllActors(Arrays.asList(1L, 2L));
    }

    @Test
    void testSearchByAllActorsByName_Success() throws Exception {
        // Given
        List<Movie> movies = Arrays.asList(savedMovie);
        when(movieService.searchByAllActorsByName(Arrays.asList("Keanu Reeves", "Laurence Fishburne")))
                .thenReturn(movies);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search/by-all-actors-by-name")
                .param("actorNames", "Keanu Reeves", "Laurence Fishburne"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].title").value("The Matrix"))
                .andExpect(jsonPath("$[0].releaseYear").value(1999));

        verify(movieService).searchByAllActorsByName(Arrays.asList("Keanu Reeves", "Laurence Fishburne"));
    }

    @Test
    void testSearchByActor_EmptyResults() throws Exception {
        // Given
        List<Movie> emptyList = Arrays.asList();
        when(movieService.searchByActor("NonExistent Actor")).thenReturn(emptyList);

        // When & Then
        mockMvc.perform(get("/api/movies/v1/search/by-actor")
                .param("actorName", "NonExistent Actor"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());

        verify(movieService).searchByActor("NonExistent Actor");
    }
}
