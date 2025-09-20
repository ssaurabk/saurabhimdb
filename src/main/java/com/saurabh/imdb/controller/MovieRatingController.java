package com.saurabh.imdb.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.saurabh.imdb.entity.MovieRating;
import com.saurabh.imdb.service.MovieRatingService;
import com.saurabh.imdb.service.MovieRatingService.RatingStatistics;

/**
 * REST controller for managing movie ratings and statistics.
 */
@RestController
@RequestMapping("api/ratings")
public class MovieRatingController {

    private final MovieRatingService movieRatingService;

    /**
     * Creates the controller with required service.
     * @param movieRatingService service for movie rating operations
     */
    public MovieRatingController(MovieRatingService movieRatingService) {
        this.movieRatingService = movieRatingService;
    }

    /**
     * Creates or updates a movie rating by a user.
     * @param userId the user ID
     * @param movieId the movie ID
     * @param rating rating value (1-10)
     * @return 201 with created rating or 400/404 on error
     */
    @PostMapping("v1/users/{userId}/movies/{movieId}")
    public ResponseEntity<MovieRating> rateMovie(@PathVariable Long userId, 
                                               @PathVariable Long movieId, 
                                               @RequestParam Integer rating) {
        try {
            MovieRating movieRating = movieRatingService.rateMovie(userId, movieId, rating);
            return ResponseEntity.status(HttpStatus.CREATED).body(movieRating);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Updates an existing movie rating by a user.
     * @param userId the user ID
     * @param movieId the movie ID
     * @param rating new rating value (1-10)
     * @return 200 with updated rating or 400/404 on error
     */
    @PutMapping("v1/users/{userId}/movies/{movieId}")
    public ResponseEntity<MovieRating> updateMovieRating(@PathVariable Long userId, 
                                                       @PathVariable Long movieId, 
                                                       @RequestParam Integer rating) {
        try {
            MovieRating movieRating = movieRatingService.rateMovie(userId, movieId, rating);
            return ResponseEntity.ok(movieRating);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Gets a user's rating for a specific movie.
     * @param userId the user ID
     * @param movieId the movie ID
     * @return 200 with rating if found, 404 if not found
     */
    @GetMapping("v1/users/{userId}/movies/{movieId}")
    public ResponseEntity<MovieRating> getUserRatingForMovie(@PathVariable Long userId, 
                                                           @PathVariable Long movieId) {
        try {
            Optional<MovieRating> rating = movieRatingService.getUserRatingForMovie(userId, movieId);
            return rating.map(ResponseEntity::ok)
                        .orElse(ResponseEntity.notFound().build());
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Gets all ratings for a specific movie.
     * @param movieId the movie ID
     * @return 200 with list of ratings or 404 if movie not found
     */
    @GetMapping("v1/movies/{movieId}")
    public ResponseEntity<List<MovieRating>> getMovieRatings(@PathVariable Long movieId) {
        try {
            List<MovieRating> ratings = movieRatingService.getMovieRatings(movieId);
            return ResponseEntity.ok(ratings);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Gets all ratings by a specific user.
     * @param userId the user ID
     * @return 200 with list of ratings or 404 if user not found
     */
    @GetMapping("v1/users/{userId}")
    public ResponseEntity<List<MovieRating>> getUserRatings(@PathVariable Long userId) {
        try {
            List<MovieRating> ratings = movieRatingService.getUserRatings(userId);
            return ResponseEntity.ok(ratings);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Deletes a user's rating for a specific movie.
     * @param userId the user ID
     * @param movieId the movie ID
     * @return 204 if deleted or 404 if not found
     */
    @DeleteMapping("v1/users/{userId}/movies/{movieId}")
    public ResponseEntity<Void> deleteUserRating(@PathVariable Long userId, 
                                               @PathVariable Long movieId) {
        try {
            movieRatingService.deleteUserRating(userId, movieId);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Gets rating statistics for a specific movie.
     * @param movieId the movie ID
     * @return 200 with statistics or 404 if movie not found
     */
    @GetMapping("v1/movies/{movieId}/statistics")
    public ResponseEntity<RatingStatistics> getMovieRatingStatistics(@PathVariable Long movieId) {
        try {
            RatingStatistics statistics = movieRatingService.getMovieRatingStatistics(movieId);
            return ResponseEntity.ok(statistics);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Rates a movie by user email (placeholder implementation).
     * @param email the user email
     * @param movieId the movie ID
     * @param rating rating value (1-10)
     * @return 400 as this endpoint is not fully implemented
     */
    @PostMapping("v1/email/{email}/movies/{movieId}")
    public ResponseEntity<MovieRating> rateMovieByEmail(@PathVariable String email, 
                                                      @PathVariable Long movieId, 
                                                      @RequestParam Integer rating) {
        try {
            // This would require getting user by email first
            // For now, we'll use a placeholder approach
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
