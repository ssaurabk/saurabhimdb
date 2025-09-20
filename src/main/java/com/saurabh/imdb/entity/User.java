package com.saurabh.imdb.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * Entity representing an application user. Passwords are stored as BCrypt
 * hashes; use {@link #setPassword(String)} or {@link #setPlainPassword(String)}
 * to update the password so it is properly encrypted before persistence.
 */
@Entity
@Table(name = "users")
public class User {

    /** Unique identifier (primary key). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display name. */
    @Column(nullable = false)
    private String name;

    /** Unique email address used for login. */
    @Column(nullable = false, unique = true)
    private String email;

    /** Date of birth. */
    @Column(name = "date_of_birth")
    private LocalDate dob;

    /** BCrypt-hashed password. */
    @Column(nullable = false)
    private String password;

    /** Transient plain password holder used before encryption. */
    private transient String plainPassword;

    /** Default JPA constructor. */
    public User() {
    }

    /**
     * Constructs a new user and encrypts the provided plain password.
     * @param name display name
     * @param email unique email
     * @param dob date of birth
     * @param password plain password to encrypt
     */
    public User(String name, String email, LocalDate dob, String password) {
        this.name = name;
        this.email = email;
        this.dob = dob;
        this.plainPassword = password;
        this.password = encryptPassword(password);
    }

    @PrePersist
    @PreUpdate
    /** Encrypts the transient plain password on persist/update lifecycle. */
    private void encryptPassword() {
        if (plainPassword != null && !plainPassword.isEmpty()) {
            this.password = encryptPassword(plainPassword);
        }
    }

    /**
     * Encrypts a plain password using BCrypt.
     * @param plainPassword the plain text password
     * @return BCrypt hash
     */
    private String encryptPassword(String plainPassword) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.encode(plainPassword);
    }

    /**
     * Verifies a plain password against the stored BCrypt hash.
     * @param plainPassword plain password to check
     * @return true if matches; false otherwise
     */
    public boolean checkPassword(String plainPassword) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        return encoder.matches(plainPassword, this.password);
    }

    // Getters and Setters
    /** Gets the identifier. */
    public Long getId() {
        return id;
    }

    /** Sets the identifier. */
    public void setId(Long id) {
        this.id = id;
    }

    /** Gets the display name. */
    public String getName() {
        return name;
    }

    /** Sets the display name. */
    public void setName(String name) {
        this.name = name;
    }

    /** Gets the email address. */
    public String getEmail() {
        return email;
    }

    /** Sets the email address. */
    public void setEmail(String email) {
        this.email = email;
    }

    /** Gets date of birth. */
    public LocalDate getDob() {
        return dob;
    }

    /** Sets date of birth. */
    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    /** Gets the BCrypt-hashed password. */
    public String getPassword() {
        return password;
    }

    /**
     * Sets and encrypts the password immediately.
     * @param password plain password
     */
    public void setPassword(String password) {
        this.plainPassword = password;
        this.password = encryptPassword(password);
    }

    /** Gets the transient plain password. */
    public String getPlainPassword() {
        return plainPassword;
    }

    /** Sets the transient plain password. */
    public void setPlainPassword(String plainPassword) {
        this.plainPassword = plainPassword;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, email, name);
    }

    /** Two users are equal if their id, email, and name are equal. */
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        User other = (User) obj;
        return Objects.equals(id, other.id) && Objects.equals(email, other.email)
                && Objects.equals(name, other.name);
    }

    /** String representation without exposing the password. */
    @Override
    public String toString() {
        return "User [id=" + id + ", name=" + name + ", email=" + email + ", dob=" + dob + "]";
    }
}
