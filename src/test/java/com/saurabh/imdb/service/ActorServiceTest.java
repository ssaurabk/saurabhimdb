package com.saurabh.imdb.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.repository.ActorRepository;

@ExtendWith(MockitoExtension.class)
class ActorServiceTest {

    @Mock
    private ActorRepository actorRepository;

    @InjectMocks
    private ActorService actorService;

    private Actor testActor;
    private Actor savedActor;

    @BeforeEach
    void setUp() {
        testActor = new Actor("Tom Hanks", 1956);
        savedActor = new Actor("Tom Hanks", 1956);
        savedActor.setId(1L);
    }

    @Test
    void testGetAllActors_Success() {
        // Given
        List<Actor> actors = Arrays.asList(savedActor);
        when(actorRepository.findAll()).thenReturn(actors);

        // When
        List<Actor> result = actorService.getAllActors();

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(savedActor, result.get(0));
        verify(actorRepository).findAll();
    }

    @Test
    void testCreateActor_Success() {
        // Given
        when(actorRepository.save(any(Actor.class))).thenReturn(savedActor);

        // When
        Actor result = actorService.createActor(testActor);

        // Then
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Tom Hanks", result.getName());
        assertEquals(1956, result.getBirthYear());
        verify(actorRepository).save(testActor);
    }

    @Test
    void testGetAllActors_EmptyList() {
        // Given
        when(actorRepository.findAll()).thenReturn(Arrays.asList());

        // When
        List<Actor> result = actorService.getAllActors();

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(actorRepository).findAll();
    }
}
