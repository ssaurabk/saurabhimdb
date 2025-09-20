package com.saurabh.imdb.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.service.ActorService;

/**
 * REST controller for managing {@link Actor} resources.
 */
@RestController
@RequestMapping("api/actors/v1")
public class ActorController {

    private final ActorService actorService;

    /**
     * Creates the controller with required dependencies.
     */
    public ActorController(ActorService actorService) {
        this.actorService = actorService;
    }

    @GetMapping
    /**
     * Returns all actors.
     */
    public ResponseEntity<List<Actor>> getAllActors() {
        return ResponseEntity.ok(actorService.getAllActors());
    }

    @PostMapping
    /**
     * Creates a new actor.
     */
    public ResponseEntity<Actor> createActor(@RequestBody Actor actor) {
        Actor created = actorService.createActor(actor);
        return ResponseEntity.ok(created);
    }
}
