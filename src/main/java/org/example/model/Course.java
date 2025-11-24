package org.example.model;

import java.io.Serializable;

/**
 * Represents an educational course with an instructor, difficulty level,
 * and category. Extends {@link Item} to inherit common item properties
 * and implements {@link Serializable} for object persistence.
 */
public class Course extends Item implements Serializable {

    /** Serialization identifier for version compatibility. */
    private static final long serialVersionUID = 1L;

    /** The instructor teaching the course. */
    private final String instructor;

    /** The difficulty level of the course (e.g., Beginner, Intermediate, Advanced). */
    private final String difficulty;

    /** The category or subject area the course belongs to. */
    private final String category;

    /**
     * Constructs a new Course instance.
     *
     * @param id         the unique identifier of the course
     * @param title      the name of the course
     * @param rating     a numerical rating representing course quality
     * @param instructor the instructor responsible for teaching the course
     * @param difficulty the difficulty level of the course
     * @param category   the subject category of the course
     */
    public Course(String id, String title, double rating, String instructor, String difficulty, String category) {
        super(id, title, rating);
        this.instructor = instructor;
        this.difficulty = difficulty;
        this.category = category;
    }

    /**
     * Returns the instructor teaching the course.
     *
     * @return the instructor name
     */
    public String getInstructor() {
        return instructor;
    }

    /**
     * Returns the difficulty level of the course.
     *
     * @return the difficulty as a string
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * Returns the subject category of the course.
     *
     * @return the course category
     */
    public String getCategory() {
        return category;
    }

    /**
     * Computes a relevance score based on the user's preferences.
     * If the course category matches one of the user's preferred genres,
     * an additional weight is added. The rating of the course contributes
     * to the final score as well.
     *
     * @param user the user for whom relevance is calculated
     * @return the computed relevance score
     */
    @Override
    public double relevance(User user) {
        double score = 0;

        if (user.getPreferredGenres().contains(this.getCategory())) {
            score += 5;
        }

        score += this.getRating();
        return score;
    }

    /**
     * Returns a formatted string describing the course, including its id,
     * title, instructor, difficulty, category, and rating.
     *
     * @return a string representation of the course
     */
    @Override
    public String toString() {
        return "Course{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", instructor='" + instructor + '\'' +
                ", difficulty='" + difficulty + '\'' +
                ", category='" + category + '\'' +
                ", rating=" + getRating() +
                '}';
    }
}
