package com.saurabh.imdb.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.entity.Movie;

@DataJpaTest
@ActiveProfiles("test")
class ActorRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ActorRepository actorRepository;

    @Autowired
    private MovieRepository movieRepository;

    private Actor actor1;
    private Actor actor2;
    private Actor actor3;
    private Movie movie1;
    private Movie movie2;

    @BeforeEach
    void setUp() {
        // Clear the database before each test
        actorRepository.deleteAll();
        movieRepository.deleteAll();
        
        // Create test actors
        actor1 = new Actor("Tom Hanks", 1956);
        actor2 = new Actor("Leonardo DiCaprio", 1974);
        actor3 = new Actor("Brad Pitt", 1963);
        
        // Create test movies
        movie1 = new Movie("Forrest Gump", 1994);
        movie2 = new Movie("Inception", 2010);
        
        // Persist actors
        entityManager.persistAndFlush(actor1);
        entityManager.persistAndFlush(actor2);
        entityManager.persistAndFlush(actor3);
        
        // Persist movies
        entityManager.persistAndFlush(movie1);
        entityManager.persistAndFlush(movie2);
        
        // Add actors to movies
        movie1.addActor(actor1);
        movie2.addActor(actor2);
        movie2.addActor(actor3);
        
        entityManager.persistAndFlush(movie1);
        entityManager.persistAndFlush(movie2);
        entityManager.clear();
    }

    @Test
    void testFindByNameContainingIgnoreCase_ExactMatch() {
        // When
        List<Actor> result = actorRepository.findByNameContainingIgnoreCase("Tom");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Tom Hanks", result.get(0).getName());
    }

    @Test
    void testFindByNameContainingIgnoreCase_CaseInsensitive() {
        // When
        List<Actor> result = actorRepository.findByNameContainingIgnoreCase("tom");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Tom Hanks", result.get(0).getName());
    }

    @Test
    void testFindByNameContainingIgnoreCase_PartialMatch() {
        // When
        List<Actor> result = actorRepository.findByNameContainingIgnoreCase("DiCaprio");

        // Then
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Leonardo DiCaprio", result.get(0).getName());
    }

    @Test
    void testFindByNameContainingIgnoreCase_NoMatch() {
        // When
        List<Actor> result = actorRepository.findByNameContainingIgnoreCase("NonExistent");

        // Then
        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    void testFindByName_ExactMatch() {
        // When
        Optional<Actor> result = actorRepository.findByName("Tom Hanks");

        // Then
        assertTrue(result.isPresent());
        assertEquals("Tom Hanks", result.get().getName());
        assertEquals(1956, result.get().getBirthYear());
    }

    @Test
    void testFindByName_NoMatch() {
        // When
        Optional<Actor> result = actorRepository.findByName("NonExistent Actor");

        // Then
        assertFalse(result.isPresent());
    }


    @Test
    void testSave() {
        // Given
        Actor newActor = new Actor("Robert De Niro", 1943);

        // When
        Actor saved = actorRepository.save(newActor);

        // Then
        assertNotNull(saved);
        assertNotNull(saved.getId());
        assertEquals("Robert De Niro", saved.getName());
        assertEquals(1943, saved.getBirthYear());
    }

    @Test
    void testFindById() {
        // Given
        Actor saved = actorRepository.save(new Actor("Test Actor", 2000));
        Long id = saved.getId();

        // When
        Optional<Actor> result = actorRepository.findById(id);

        // Then
        assertTrue(result.isPresent());
        assertEquals("Test Actor", result.get().getName());
        assertEquals(2000, result.get().getBirthYear());
    }

    @Test
    void testDelete() {
        // Given
        Actor saved = actorRepository.save(new Actor("To Delete", 2000));
        Long id = saved.getId();

        // When
        actorRepository.delete(saved);

        // Then
        Optional<Actor> result = actorRepository.findById(id);
        assertFalse(result.isPresent());
    }

    @Test
    void testFindAll() {
        // When
        List<Actor> result = actorRepository.findAll();

        // Then
        assertNotNull(result);
        assertEquals(3, result.size());
        assertTrue(result.stream().anyMatch(a -> a.getName().equals("Tom Hanks")));
        assertTrue(result.stream().anyMatch(a -> a.getName().equals("Leonardo DiCaprio")));
        assertTrue(result.stream().anyMatch(a -> a.getName().equals("Brad Pitt")));
    }
}
