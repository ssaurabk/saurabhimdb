package com.saurabh.imdb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.entity.MovieRating;
import com.saurabh.imdb.entity.User;

/**
 * Repository for {@link MovieRating} entities with custom queries for ratings and statistics.
 */
public interface MovieRatingRepository extends JpaRepository<MovieRating, Long> {

    Optional<MovieRating> findByUserAndMovie(User user, Movie movie);

    List<MovieRating> findByMovie(Movie movie);

    List<MovieRating> findByUser(User user);

    @Query("SELECT AVG(mr.rating) FROM MovieRating mr WHERE mr.movie = :movie")
    Double findAverageRatingByMovie(@Param("movie") Movie movie);

    @Query("SELECT COUNT(mr) FROM MovieRating mr WHERE mr.movie = :movie")
    Long countRatingsByMovie(@Param("movie") Movie movie);

    @Query("SELECT mr FROM MovieRating mr WHERE mr.user = :user AND mr.movie = :movie")
    Optional<MovieRating> findUserRatingForMovie(@Param("user") User user, @Param("movie") Movie movie);

    @Query("SELECT mr FROM MovieRating mr WHERE mr.movie.id = :movieId")
    List<MovieRating> findByMovieId(@Param("movieId") Long movieId);

    @Query("SELECT mr FROM MovieRating mr WHERE mr.user.id = :userId")
    List<MovieRating> findByUserId(@Param("userId") Long userId);
}
