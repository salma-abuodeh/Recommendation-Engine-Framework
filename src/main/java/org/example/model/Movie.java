package org.example.model;

import java.io.Serializable;

/**
 * Represents a movie item with attributes such as director, duration,
 * and genre. Extends {@link Item} to inherit common item properties
 * and implements {@link Serializable} for object persistence.
 */
public class Movie extends Item implements Serializable {

    /** Serialization identifier for ensuring version compatibility. */
    private static final long serialVersionUID = 1L;

    /** The director of the movie. */
    private String director;

    /** The duration of the movie in minutes. */
    private int duration;

    /** The movie's genre (e.g., Action, Drama, Sci-Fi). */
    private String genre;

    /**
     * Constructs a new Movie instance.
     *
     * @param id        the unique identifier of the movie
     * @param title     the title of the movie
     * @param director  the movie's director
     * @param genre     the genre the movie belongs to
     * @param duration  the duration of the movie in minutes
     * @param rating    the average rating of the movie
     */
    public Movie(String id, String title, String director, String genre, int duration, double rating) {
        super(id, title, rating);
        this.director = director;
        this.genre = genre;
        this.duration = duration;
    }

    /**
     * Returns the director of the movie.
     *
     * @return the director's name
     */
    public String getDirector() {
        return director;
    }

    /**
     * Sets the director of the movie.
     *
     * @param director the new director's name
     */
    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * Returns the movie's duration in minutes.
     *
     * @return the duration value
     */
    public int getDuration() {
        return duration;
    }

    /**
     * Sets the movie's duration.
     *
     * @param duration the duration in minutes
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    /**
     * Returns the genre of the movie.
     *
     * @return the movie's genre
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Sets the genre of the movie.
     *
     * @param genre the genre to assign
     */
    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Computes a relevance score for the movie based on the user's preferred genres
     * and the movie's rating. If the movie's genre is among the user's preferences,
     * a bonus score is added.
     *
     * @param user the user for whom relevance is calculated
     * @return the computed relevance score
     */
    @Override
    public double relevance(User user) {
        double score = 0;

        if (user.getPreferredGenres().contains(this.getGenre())) {
            score += 5;
        }

        score += this.getRating();
        return score;
    }

    /**
     * Returns a string representation of the movie, including id, title,
     * director, genre, duration, and rating.
     *
     * @return a formatted description of the movie
     */
    @Override
    public String toString() {
        return "Movie{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", director='" + director + '\'' +
                ", genre='" + genre + '\'' +
                ", duration=" + duration +
                ", rating=" + getRating() +
                '}';
    }
}
