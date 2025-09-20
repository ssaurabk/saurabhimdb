package com.saurabh.imdb.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.service.MovieService;

/**
 * REST controller exposing CRUD and search operations for {@link Movie}.
 */
@RestController
@RequestMapping("api/movies")
public class MovieController {

	private final MovieService movieService;

	/**
	 * Creates the controller with required dependencies.
	 * @param movieService business service for movies
	 */
	public MovieController(MovieService movieService) {
		this.movieService = movieService;
	}

	@GetMapping("v1/{id}")
	/**
	 * Gets a movie by id.
	 * @param id movie identifier
	 * @return 200 with movie if found
	 */
	public ResponseEntity<Movie> getById(@PathVariable Long id) {
		return ResponseEntity.ok(movieService.getMovieById(id));
	}

	@PostMapping("v1")
	/**
	 * Creates a new movie.
	 * @param movie payload
	 * @return 201 with created entity
	 */
	public ResponseEntity<Movie> create(@RequestBody Movie movie) {
		Movie created = movieService.createMovie(movie);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

	@PutMapping("v1/{id}")
	/**
	 * Updates an existing movie.
	 * @param id identifier
	 * @param movie payload
	 * @return 200 with updated entity
	 */
	public ResponseEntity<Movie> update(@PathVariable Long id, @RequestBody Movie movie) {
		Movie updated = movieService.updateMovie(id, movie);
		return ResponseEntity.ok(updated);
	}

	@DeleteMapping("v1/{id}")
	/**
	 * Deletes a movie by id.
	 * @param id identifier
	 * @return 204 when deleted
	 */
	public ResponseEntity<Movie> delete(@PathVariable Long id) {
		movieService.delete(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("v1/search")
	/**
	 * Searches movies by optional title and release year.
	 * @param title optional title substring
	 * @param releaseYear optional year
	 * @return list of matches
	 */
	public ResponseEntity<List<Movie>> search(@RequestParam(required = false) String title,
			@RequestParam(required = false) Integer releaseYear) {
		return ResponseEntity.ok(movieService.search(releaseYear, title));
	}

	@PostMapping("v1/{movieId}/actors/{actorId}")
	/**
	 * Associates an existing actor to a movie.
	 * @param movieId movie id
	 * @param actorId actor id
	 * @return updated movie
	 */
	public ResponseEntity<Movie> addActorToMovie(@PathVariable Long movieId, @PathVariable Long actorId) {
		Movie updatedMovie = movieService.addActorToMovie(movieId, actorId);
		return ResponseEntity.ok(updatedMovie);
	}

	@DeleteMapping("v1/{movieId}/actors/{actorId}")
	/**
	 * Removes an actor association from a movie.
	 * @param movieId movie id
	 * @param actorId actor id
	 * @return updated movie
	 */
	public ResponseEntity<Movie> removeActorFromMovie(@PathVariable Long movieId, @PathVariable Long actorId) {
		Movie updatedMovie = movieService.removeActorFromMovie(movieId, actorId);
		return ResponseEntity.ok(updatedMovie);
	}

	@PostMapping("v1/{movieId}/actors/by-name/{actorName}")
	/**
	 * Associates an actor by name to a movie, creating/looking up the actor.
	 * @param movieId movie id
	 * @param actorName actor name
	 * @return updated movie
	 */
	public ResponseEntity<Movie> addActorToMovieByName(@PathVariable Long movieId, @PathVariable String actorName) {
		Movie updatedMovie = movieService.addActorToMovieByName(movieId, actorName);
		return ResponseEntity.ok(updatedMovie);
	}

	@DeleteMapping("v1/{movieId}/actors/by-name/{actorName}")
	/**
	 * Removes an actor association by name from a movie.
	 * @param movieId movie id
	 * @param actorName actor name
	 * @return updated movie
	 */
	public ResponseEntity<Movie> removeActorFromMovieByName(@PathVariable Long movieId, @PathVariable String actorName) {
		Movie updatedMovie = movieService.removeActorFromMovieByName(movieId, actorName);
		return ResponseEntity.ok(updatedMovie);
	}

	@GetMapping("v1/search/by-actor")
	/**
	 * Searches movies by actor name (partial match supported by service).
	 * @param actorName actor name
	 * @return list of matches
	 */
	public ResponseEntity<List<Movie>> searchByActor(@RequestParam String actorName) {
		return ResponseEntity.ok(movieService.searchByActor(actorName));
	}

	@GetMapping("v1/search/by-all-actors")
	/**
	 * Searches movies featuring all actors identified by the given ids.
	 */
	public ResponseEntity<List<Movie>> searchByAllActors(@RequestParam List<Long> actorIds) {
		return ResponseEntity.ok(movieService.searchByAllActors(actorIds));
	}

	@GetMapping("v1/search/by-all-actors-by-name")
	/**
	 * Searches movies featuring all actors with the given names.
	 */
	public ResponseEntity<List<Movie>> searchByAllActorsByName(@RequestParam List<String> actorNames) {
		return ResponseEntity.ok(movieService.searchByAllActorsByName(actorNames));
	}

}
