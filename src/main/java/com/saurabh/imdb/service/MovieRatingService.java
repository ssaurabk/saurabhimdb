package com.saurabh.imdb.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.saurabh.imdb.entity.Movie;
import com.saurabh.imdb.entity.MovieRating;
import com.saurabh.imdb.entity.User;
import com.saurabh.imdb.exception.MovieNotFoundException;
import com.saurabh.imdb.exception.UserNotFoundException;
import com.saurabh.imdb.repository.MovieRatingRepository;
import com.saurabh.imdb.repository.MovieRepository;
import com.saurabh.imdb.repository.UserRepository;

/**
 * Service for managing movie ratings and calculating average ratings.
 * Handles CRUD operations for ratings and maintains movie average ratings.
 */
@Service
public class MovieRatingService {

    private final MovieRatingRepository movieRatingRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    /**
     * Creates the service with required repositories.
     * @param movieRatingRepository repository for movie ratings
     * @param movieRepository repository for movies
     * @param userRepository repository for users
     */
    public MovieRatingService(MovieRatingRepository movieRatingRepository, 
                             MovieRepository movieRepository, 
                             UserRepository userRepository) {
        this.movieRatingRepository = movieRatingRepository;
        this.movieRepository = movieRepository;
        this.userRepository = userRepository;
    }

    /**
     * Rates a movie by a user. Creates a new rating or updates existing one.
     * @param userId the user ID
     * @param movieId the movie ID
     * @param rating rating value (1-10)
     * @return the saved MovieRating
     * @throws IllegalArgumentException if rating is not between 1 and 10
     * @throws UserNotFoundException if user is not found
     * @throws MovieNotFoundException if movie is not found
     */
    @Transactional
    public MovieRating rateMovie(Long userId, Long movieId, Integer rating) {
        // Validate rating range
        if (rating < 1 || rating > 10) {
            throw new IllegalArgumentException("Rating must be between 1 and 10");
        }

        // Get user and movie
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + movieId));

        // Check if user already rated this movie
        Optional<MovieRating> existingRating = movieRatingRepository.findByUserAndMovie(user, movie);
        
        MovieRating movieRating;
        if (existingRating.isPresent()) {
            // Update existing rating
            movieRating = existingRating.get();
            movieRating.setRating(rating);
        } else {
            // Create new rating
            movieRating = new MovieRating(user, movie, rating);
        }

        // Save the rating
        movieRating = movieRatingRepository.save(movieRating);
        
        // Update movie's average rating
        updateMovieAverageRating(movie);
        
        return movieRating;
    }

    /**
     * Gets a user's rating for a specific movie.
     * @param userId the user ID
     * @param movieId the movie ID
     * @return Optional containing the rating if found
     * @throws UserNotFoundException if user is not found
     * @throws MovieNotFoundException if movie is not found
     */
    public Optional<MovieRating> getUserRatingForMovie(Long userId, Long movieId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + movieId));

        return movieRatingRepository.findByUserAndMovie(user, movie);
    }

    /**
     * Gets all ratings for a specific movie.
     * @param movieId the movie ID
     * @return list of all ratings for the movie
     * @throws MovieNotFoundException if movie is not found
     */
    public List<MovieRating> getMovieRatings(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + movieId));
        
        return movieRatingRepository.findByMovie(movie);
    }

    /**
     * Gets all ratings by a specific user.
     * @param userId the user ID
     * @return list of all ratings by the user
     * @throws UserNotFoundException if user is not found
     */
    public List<MovieRating> getUserRatings(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        return movieRatingRepository.findByUser(user);
    }

    /**
     * Deletes a user's rating for a specific movie.
     * @param userId the user ID
     * @param movieId the movie ID
     * @throws UserNotFoundException if user is not found
     * @throws MovieNotFoundException if movie is not found
     */
    @Transactional
    public void deleteUserRating(Long userId, Long movieId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + movieId));

        Optional<MovieRating> rating = movieRatingRepository.findByUserAndMovie(user, movie);
        if (rating.isPresent()) {
            movieRatingRepository.delete(rating.get());
            updateMovieAverageRating(movie);
        }
    }

    /**
     * Updates the average rating for a movie based on all its ratings.
     * @param movie the movie to update
     */
    @Transactional
    public void updateMovieAverageRating(Movie movie) {
        Double averageRating = movieRatingRepository.findAverageRatingByMovie(movie);
        
        if (averageRating != null) {
            // Round to 2 decimal places
            BigDecimal bd = new BigDecimal(averageRating);
            bd = bd.setScale(2, RoundingMode.HALF_UP);
            movie.setAverageRating(bd.floatValue());
        } else {
            movie.setAverageRating(null);
        }
        
        movieRepository.save(movie);
    }

    /**
     * Gets rating statistics for a specific movie.
     * @param movieId the movie ID
     * @return RatingStatistics containing average rating and total count
     * @throws MovieNotFoundException if movie is not found
     */
    public RatingStatistics getMovieRatingStatistics(Long movieId) {
        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found with id: " + movieId));

        Double averageRating = movieRatingRepository.findAverageRatingByMovie(movie);
        Long totalRatings = movieRatingRepository.countRatingsByMovie(movie);

        return new RatingStatistics(
            averageRating != null ? roundToTwoDecimals(averageRating) : 0.0,
            totalRatings != null ? totalRatings : 0L
        );
    }

    /**
     * Helper method to round a double value to 2 decimal places.
     * @param value the value to round
     * @return rounded value or 0.0 if input is null
     */
    private Double roundToTwoDecimals(Double value) {
        if (value == null) return 0.0;
        BigDecimal bd = new BigDecimal(value);
        bd = bd.setScale(2, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

    /**
     * Inner class representing rating statistics for a movie.
     */
    public static class RatingStatistics {
        private final Double averageRating;
        private final Long totalRatings;

        /**
         * Creates rating statistics.
         * @param averageRating the average rating value
         * @param totalRatings the total number of ratings
         */
        public RatingStatistics(Double averageRating, Long totalRatings) {
            this.averageRating = averageRating;
            this.totalRatings = totalRatings;
        }

        /**
         * Gets the average rating.
         * @return average rating value
         */
        public Double getAverageRating() {
            return averageRating;
        }

        /**
         * Gets the total number of ratings.
         * @return total rating count
         */
        public Long getTotalRatings() {
            return totalRatings;
        }
    }
}
