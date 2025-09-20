package com.saurabh.imdb.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.repository.ActorRepository;

@Service
/** Service layer for {@link Actor} CRUD operations. */
public class ActorService {

    private final ActorRepository actorRepository;

    /** Creates the service with required repository. */
    public ActorService(ActorRepository actorRepository) {
        this.actorRepository = actorRepository;
    }

    /** Returns all actors. */
    public List<Actor> getAllActors() {
        return actorRepository.findAll();
    }

    /** Creates and persists a new actor. */
    public Actor createActor(Actor actor) {
        return actorRepository.save(actor);
    }
}
