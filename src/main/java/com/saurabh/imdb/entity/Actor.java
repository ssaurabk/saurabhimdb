package com.saurabh.imdb.entity;

import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entity representing an actor. Actors can be associated with many movies.
 */
@Entity
@Table(name = "Actor")
public class Actor {

	/** Unique identifier (primary key). */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Actor's full name. */
	@Column(nullable = false)
	private String name;

	/** Birth year of the actor. */
	@Column(name = "birth_year")
	private Integer birthYear;

	/** Default JPA constructor. */
	public Actor() {
	}

	/**
	 * Creates a new Actor.
	 * @param name actor's name
	 * @param birthYear year of birth
	 */
	public Actor(String name, Integer birthYear) {
		super();
		this.name = name;
		this.birthYear = birthYear;
	}

	/** Gets the identifier. */
	public Long getId() {
		return id;
	}

	/** Sets the identifier. */
	public void setId(Long id) {
		this.id = id;
	}

	/** Gets the actor's name. */
	public String getName() {
		return name;
	}

	/** Sets the actor's name. */
	public void setName(String name) {
		this.name = name;
	}

	/** Gets the birth year. */
	public Integer getBirthYear() {
		return birthYear;
	}

	/** Sets the birth year. */
	public void setBirthYear(Integer birthYear) {
		this.birthYear = birthYear;
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, birthYear);
	}

	/** Two actors are equal if their id, name and birthYear are equal. */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Actor other = (Actor) obj;
		return Objects.equals(id, other.id) && Objects.equals(name, other.name)
				&& Objects.equals(birthYear, other.birthYear);
	}

	/** String representation with identifier, name and birth year. */
	@Override
	public String toString() {
		return "Actor [id=" + id + ", name=" + name + ", birthYear=" + birthYear + "]";
	}
}
