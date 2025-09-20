package com.saurabh.imdb.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.saurabh.imdb.entity.Movie;

/**
 * Repository for {@link Movie} entities with common search queries.
 */
public interface MovieRepository extends JpaRepository<Movie, Long> {

	List<Movie> findByTitleContainingIgnoreCase(String title);

	List<Movie> findByReleaseYear(Integer releaseYear);

	List<Movie> findByTitleContainingIgnoreCaseAndReleaseYear(String title, Integer releaseYear);

	@Query("SELECT DISTINCT m FROM Movie m JOIN m.actors a WHERE a.name = :actorName")
	List<Movie> findMoviesByActorName(@Param("actorName") String actorName);

	@Query("SELECT DISTINCT m FROM Movie m JOIN m.actors a WHERE a.id IN :actorIds GROUP BY m HAVING COUNT(DISTINCT a.id) = :actorCount")
	List<Movie> findMoviesByAllActors(@Param("actorIds") List<Long> actorIds, @Param("actorCount") Long actorCount);

}
