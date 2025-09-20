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
import com.saurabh.imdb.service.ActorService;

@WebMvcTest(ActorController.class)
class ActorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ActorService actorService;

    @Autowired
    private ObjectMapper objectMapper;

    private Actor testActor;
    private Actor savedActor;

    @BeforeEach
    void setUp() {
        testActor = new Actor("Tom Hanks", 1956);
        savedActor = new Actor("Tom Hanks", 1956);
        savedActor.setId(1L);
    }

    @Test
    void testGetAllActors_Success() throws Exception {
        // Given
        List<Actor> actors = Arrays.asList(savedActor);
        when(actorService.getAllActors()).thenReturn(actors);

        // When & Then
        mockMvc.perform(get("/api/actors/v1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Tom Hanks"))
                .andExpect(jsonPath("$[0].birthYear").value(1956));

        verify(actorService).getAllActors();
    }

    @Test
    void testCreateActor_Success() throws Exception {
        // Given
        when(actorService.createActor(any(Actor.class))).thenReturn(savedActor);

        // When & Then
        mockMvc.perform(post("/api/actors/v1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(testActor)))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Tom Hanks"))
                .andExpect(jsonPath("$.birthYear").value(1956));

        verify(actorService).createActor(any(Actor.class));
    }

    @Test
    void testGetAllActors_EmptyList() throws Exception {
        // Given
        when(actorService.getAllActors()).thenReturn(Arrays.asList());

        // When & Then
        mockMvc.perform(get("/api/actors/v1"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());

        verify(actorService).getAllActors();
    }
}
