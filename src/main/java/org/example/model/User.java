package org.example.model;

import java.io.Serializable;
import java.util.List;

/**
 * Represents a user in the recommendation system, storing personal preferences
 * such as preferred genres and minimum acceptable rating for recommended items.
 * Implements {@link Serializable} to support object persistence.
 */
public class User implements Serializable {

    /** Serialization identifier for version compatibility. */
    private static final long serialVersionUID = 1L;

    /** Unique identifier for the user. */
    private String id;

    /** The user's name. */
    private String name;

    /** A list of genres that the user prefers. */
    private List<String> preferredGenres;

    /** The minimum rating threshold the user is willing to consider. */
    private double minRating;

    /**
     * Constructs a new User with the specified attributes.
     *
     * @param id              the unique identifier of the user
     * @param name            the user's name
     * @param preferredGenres a list of genres the user prefers
     * @param minRating       the minimum rating of items the user will consider
     */
    public User(String id, String name, List<String> preferredGenres, double minRating) {
        this.id = id;
        this.name = name;
        this.preferredGenres = preferredGenres;
        this.minRating = minRating;
    }

    /**
     * Returns the unique identifier of the user.
     *
     * @return the user's ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the user's name.
     *
     * @return the user's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the list of genres the user prefers.
     *
     * @return a list of preferred genres
     */
    public List<String> getPreferredGenres() {
        return preferredGenres;
    }

    /**
     * Returns the minimum item rating the user is willing to accept.
     *
     * @return the minimum acceptable rating
     */
    public double getMinRating() {
        return minRating;
    }

    /**
     * Returns a string representation of the user, including
     * ID, name, preferred genres, and minimum rating threshold.
     *
     * @return a formatted string representation of the user
     */
    @Override
    public String toString() {
        return "id=" + id +
                ", name='" + name + "'" +
                ", genres=" + preferredGenres +
                ", minRating=" + minRating;
    }
}
