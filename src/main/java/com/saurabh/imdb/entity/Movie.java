package com.saurabh.imdb.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

/**
 * Entity representing a movie in the catalog. A movie has a title, release
 * year, an optional cached average rating, and a list of associated actors.
 */
@Entity
@Table(name = "Movie")
public class Movie {

	/** Unique identifier (primary key). */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Movie title. */
	@Column(nullable = false)
	private String title;

	/** Four-digit year when the movie was released. */
	@Column(name = "release_year")
	private Integer releaseYear;

	/**
	 * Denormalized average rating (e.g., from 1 to 10) computed from user
	 * ratings. May be null if not yet calculated.
	 */
	@Column(name = "average_rating")
	private Float averageRating;

	/**
	 * Actors featured in this movie. Relation is many-to-many using the
	 * join-table {@code movie_actor}.
	 */
	@ManyToMany(fetch = FetchType.LAZY, cascade = { CascadeType.PERSIST, CascadeType.MERGE })
	@JoinTable(name = "movie_actor", joinColumns = @JoinColumn(name = "movie_id"), inverseJoinColumns = @JoinColumn(name = "actor_id"))
	private List<Actor> actors = new ArrayList<>();

	/** Default JPA constructor. */
	public Movie() {
		
	}

	/**
	 * Creates a new Movie with required attributes.
	 *
	 * @param title the movie title
	 * @param releaseYear the year of release
	 */
	public Movie(String title, Integer releaseYear) {
		super();
		this.title = title;
		this.releaseYear = releaseYear;
	}

	/**
	 * Gets the movie title.
	 * @return title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * Sets the movie title.
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * Gets the release year.
	 * @return release year
	 */
	public Integer getReleaseYear() {
		return releaseYear;
	}

	/**
	 * Sets the release year.
	 * @param releaseYear the year to set
	 */
	public void setReleaseYear(Integer releaseYear) {
		this.releaseYear = releaseYear;
	}

	/**
	 * Gets the cached average rating.
	 * @return average rating or null
	 */
	public Float getAverageRating() {
		return averageRating;
	}

	/**
	 * Sets the cached average rating.
	 * @param averageRating the average to set
	 */
	public void setAverageRating(Float averageRating) {
		this.averageRating = averageRating;
	}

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
	 * Gets the actors list.
	 * @return actors
	 */
	public List<Actor> getActors() {
		return actors;
	}

	/**
	 * Replaces the actors list.
	 * @param actors new list
	 */
	public void setActors(List<Actor> actors) {
		this.actors = actors;
	}

	/**
	 * Adds an actor to the movie if not already present.
	 * @param actor actor to add
	 */
	public void addActor(Actor actor) {
		if (actor != null && !actors.contains(actor)) {
			actors.add(actor);
		}
	}

	/**
	 * Removes the specified actor from the movie if present.
	 * @param actor actor to remove
	 */
	public void removeActor(Actor actor) {
		if (actor != null) {
			actors.remove(actor);
		}
	}

	/**
	 * Removes an actor by identifier from the actors list.
	 * @param actorId id of the actor to remove
	 */
	public void removeActorById(Long actorId) {
		actors.removeIf(actor -> actor.getId() != null && actor.getId().equals(actorId));
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, releaseYear, title);
	}

	/**
	 * Two movies are equal if their id, releaseYear and title are equal.
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Movie other = (Movie) obj;
		return Objects.equals(id, other.id) && Objects.equals(releaseYear, other.releaseYear)
				&& Objects.equals(title, other.title);
	}
}
