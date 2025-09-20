package com.saurabh.imdb.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saurabh.imdb.entity.Actor;
import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.exception.MovieNotFoundException;
import com.saurabh.imdb.repository.ActorRepository;
import com.saurabh.imdb.repository.MovieRepository;

@Service
/**
 * Service layer for managing {@link Movie} and its association with
 * {@link Actor}. Provides CRUD operations and various search utilities.
 */
public class MovieService {

	private final MovieRepository movieRepository;
	private final ActorRepository actorRepository;

	/** Creates the service with required repositories. */
	public MovieService(MovieRepository movieRepository, ActorRepository actorRepository) {
		this.movieRepository = movieRepository;
		this.actorRepository = actorRepository;
	}

	/** Returns a movie by id or throws if not found. */
	public Movie getMovieById(Long id) {
		return movieRepository.findById(id).orElseThrow(() -> new MovieNotFoundException("movie not found!!"));
	}

	/** Persists a new movie. */
	public Movie createMovie(Movie movie) {
		return movieRepository.save(movie);
	}

	/** Updates title and releaseYear of an existing movie. */
	public Movie updateMovie(Long id, Movie movie) {
		Movie existing = getMovieById(id);
		existing.setReleaseYear(movie.getReleaseYear());
		existing.setTitle(movie.getTitle());
		return movieRepository.save(existing);
	}

	/** Deletes a movie by id. */
	public void delete(Long id) {
		movieRepository.delete(getMovieById(id));
	}

	/**
	 * Searches movies filtered by optional title and/or releaseYear.
	 */
	public List<Movie> search(Integer releaseYear, String title) {
		if (title != null && !title.trim().isEmpty() && releaseYear != null) {
			return movieRepository.findByTitleContainingIgnoreCaseAndReleaseYear(title, releaseYear);
		}
		if (releaseYear != null) {
			return movieRepository.findByReleaseYear(releaseYear);
		}
		if (title != null && !title.trim().isEmpty()) {
			return movieRepository.findByTitleContainingIgnoreCase(title);
		}
		return movieRepository.findAll();
	}

	/** Adds an existing actor to a movie. */
	@Transactional
	public Movie addActorToMovie(Long movieId, Long actorId) {
		Movie movie = getMovieById(movieId);
		Actor actor = actorRepository.findById(actorId)
				.orElseThrow(() -> new RuntimeException("Actor not found with id: " + actorId));
		
		movie.addActor(actor);
		return movieRepository.save(movie);
	}

	/** Removes an actor from a movie by id. */
	@Transactional
	public Movie removeActorFromMovie(Long movieId, Long actorId) {
		Movie movie = getMovieById(movieId);
		movie.removeActorById(actorId);
		return movieRepository.save(movie);
	}

	/** Adds an actor by name to a movie. */
	@Transactional
	public Movie addActorToMovieByName(Long movieId, String actorName) {
		Movie movie = getMovieById(movieId);
		Actor actor = actorRepository.findByName(actorName)
				.orElseThrow(() -> new RuntimeException("Actor not found with name: " + actorName));
		
		movie.addActor(actor);
		return movieRepository.save(movie);
	}

	/** Removes an actor by name from a movie. */
	@Transactional
	public Movie removeActorFromMovieByName(Long movieId, String actorName) {
		Movie movie = getMovieById(movieId);
		Actor actor = actorRepository.findByName(actorName)
				.orElseThrow(() -> new RuntimeException("Actor not found with name: " + actorName));
		
		movie.removeActor(actor);
		return movieRepository.save(movie);
	}

	/** Finds movies by actor name. */
	public List<Movie> searchByActor(String actorName) {
		return movieRepository.findMoviesByActorName(actorName);
	}

	/** Finds movies that include all actors specified by ids. */
	public List<Movie> searchByAllActors(List<Long> actorIds) {
		if (actorIds == null || actorIds.isEmpty()) {
			return List.of();
		}
		
		return movieRepository.findMoviesByAllActors(actorIds, (long) actorIds.size());
	}

	/** Finds movies that include all actors specified by names. */
	public List<Movie> searchByAllActorsByName(List<String> actorNames) {
		if (actorNames == null || actorNames.isEmpty()) {
			return List.of();
		}
		
		List<Long> actorIds = actorNames.stream()
				.map(name -> actorRepository.findByName(name))
				.filter(Optional::isPresent)
				.map(Optional::get)
				.map(Actor::getId)
				.toList();
		
		if (actorIds.size() != actorNames.size()) {
			throw new RuntimeException("One or more actors not found");
		}
		
		return searchByAllActors(actorIds);
	}

}
