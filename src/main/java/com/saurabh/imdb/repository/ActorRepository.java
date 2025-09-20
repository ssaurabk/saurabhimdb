package com.saurabh.imdb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.saurabh.imdb.entity.Actor;

/** Repository for {@link Actor} entities. */
public interface ActorRepository extends JpaRepository<Actor, Long> {

	List<Actor> findByNameContainingIgnoreCase(String name);

	Optional<Actor> findByName(String name);

}
