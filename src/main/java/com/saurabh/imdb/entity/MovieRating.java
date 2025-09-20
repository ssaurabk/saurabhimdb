package com.saurabh.imdb.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Entity representing a user's rating for a movie. Each user can rate a movie
 * at most once, enforced by a unique constraint on {@code (user_id, movie_id)}.
 */
@Entity
@Table(name = "movie_ratings", 
       uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "movie_id"}))
public class MovieRating {

    /** Unique identifier (primary key). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** The user who authored the rating. */
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    /** The movie being rated. */
    @ManyToOne
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    /** Rating value from 1 to 10. */
    @Column(nullable = false)
    private Integer rating; // Rating from 1 to 10

    /** Default JPA constructor. */
    public MovieRating() {
    }

    /**
     * Creates a new {@link MovieRating}.
     * @param user the rating author
     * @param movie the rated movie
     * @param rating value in range 1..10
     */
    public MovieRating(User user, Movie movie, Integer rating) {
        this.user = user;
        this.movie = movie;
        this.rating = rating;
    }

    // Getters and Setters
    /**
     * Gets the identifier.
     * @return id
     */
    public Long getId() {
        return id;
    }

    /**
     * Sets the identifier.
     * @param id the id to set
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Gets the rating author.
     * @return user
     */
    public User getUser() {
        return user;
    }

    /**
     * Sets the rating author.
     * @param user rating author
     */
    public void setUser(User user) {
        this.user = user;
    }

    /**
     * Gets the rated movie.
     * @return movie
     */
    public Movie getMovie() {
        return movie;
    }

    /**
     * Sets the rated movie.
     * @param movie rated movie
     */
    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    /**
     * Gets the rating value.
     * @return rating value
     */
    public Integer getRating() {
        return rating;
    }

    /**
     * Sets the rating value.
     * @param rating value 1..10
     */
    public void setRating(Integer rating) {
        this.rating = rating;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, movie, rating);
    }

    /** Two ratings are equal if their id, user, movie, and rating are equal. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        MovieRating other = (MovieRating) obj;
        return Objects.equals(id, other.id) && Objects.equals(user, other.user)
                && Objects.equals(movie, other.movie) && Objects.equals(rating, other.rating);
    }

    /** String representation showing user name, movie title and rating. */
    @Override
    public String toString() {
        return "MovieRating [id=" + id + ", user=" + user.getName() + ", movie=" + movie.getTitle() + ", rating=" + rating + "]";
    }
}
