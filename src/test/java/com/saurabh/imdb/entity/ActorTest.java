package com.saurabh.imdb.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ActorTest {

    private Actor actor;
    private Actor anotherActor;

    @BeforeEach
    void setUp() {
        actor = new Actor("Tom Hanks", 1956);
        anotherActor = new Actor("Leonardo DiCaprio", 1974);
    }

    @Test
    void testDefaultConstructor() {
        Actor defaultActor = new Actor();
        assertNotNull(defaultActor);
        assertNull(defaultActor.getId());
        assertNull(defaultActor.getName());
        assertNull(defaultActor.getBirthYear());
    }

    @Test
    void testParameterizedConstructor() {
        Actor newActor = new Actor("Brad Pitt", 1963);
        assertNotNull(newActor);
        assertNull(newActor.getId()); // ID should be null before persistence
        assertEquals("Brad Pitt", newActor.getName());
        assertEquals(1963, newActor.getBirthYear());
    }

    @Test
    void testGettersAndSetters() {
        Actor testActor = new Actor();
        
        // Test setters and getters
        testActor.setName("Robert De Niro");
        testActor.setBirthYear(1943);
        testActor.setId(1L);
        
        assertEquals("Robert De Niro", testActor.getName());
        assertEquals(1943, testActor.getBirthYear());
        assertEquals(1L, testActor.getId());
    }

    @Test
    void testEqualsWithSameObject() {
        assertTrue(actor.equals(actor));
    }

    @Test
    void testEqualsWithNull() {
        assertFalse(actor.equals(null));
    }

    @Test
    void testEqualsWithDifferentClass() {
        String notAnActor = "Not an actor";
        assertFalse(actor.equals(notAnActor));
    }

    @Test
    void testEqualsWithSameValues() {
        Actor sameActor = new Actor("Tom Hanks", 1956);
        sameActor.setId(actor.getId());
        
        assertEquals(actor, sameActor);
    }

    @Test
    void testEqualsWithDifferentValues() {
        assertNotEquals(actor, anotherActor);
    }

    @Test
    void testEqualsWithNullId() {
        Actor actor1 = new Actor("Test", 2020);
        Actor actor2 = new Actor("Test", 2020);
        
        // Both have null IDs, should be equal
        assertEquals(actor1, actor2);
    }

    @Test
    void testEqualsWithDifferentIds() {
        Actor actor1 = new Actor("Test", 2020);
        Actor actor2 = new Actor("Test", 2020);
        
        actor1.setId(1L);
        actor2.setId(2L);
        
        assertNotEquals(actor1, actor2);
    }

    @Test
    void testHashCodeConsistency() {
        int hash1 = actor.hashCode();
        int hash2 = actor.hashCode();
        
        assertEquals(hash1, hash2);
    }

    @Test
    void testHashCodeWithSameValues() {
        Actor sameActor = new Actor("Tom Hanks", 1956);
        sameActor.setId(actor.getId());
        
        assertEquals(actor.hashCode(), sameActor.hashCode());
    }

    @Test
    void testHashCodeWithDifferentValues() {
        assertNotEquals(actor.hashCode(), anotherActor.hashCode());
    }

    @Test
    void testToString() {
        String actorString = actor.toString();
        assertNotNull(actorString);
        assertTrue(actorString.contains("Actor"));
        assertTrue(actorString.contains("Tom Hanks"));
        assertTrue(actorString.contains("1956"));
    }

    @Test
    void testEqualsWithNullFields() {
        Actor actorWithNullName = new Actor(null, 1956);
        Actor actorWithNullYear = new Actor("Test", null);
        
        assertNotEquals(actor, actorWithNullName);
        assertNotEquals(actor, actorWithNullYear);
        assertNotEquals(actorWithNullName, actorWithNullYear);
    }

    @Test
    void testHashCodeWithNullFields() {
        Actor actorWithNullName = new Actor(null, 1956);
        Actor actorWithNullYear = new Actor("Test", null);
        
        // Hash codes should still be consistent
        assertEquals(actorWithNullName.hashCode(), actorWithNullName.hashCode());
        assertEquals(actorWithNullYear.hashCode(), actorWithNullYear.hashCode());
    }
}
