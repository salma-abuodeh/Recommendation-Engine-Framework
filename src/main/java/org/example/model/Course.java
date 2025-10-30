package org.example.model;

public class Course extends Item {

    private final String instructor;
    private final String difficulty;
    private final String category;

    public Course(String id, String title, double rating, String instructor, String difficulty, String category) {
        super(id, title, rating);
        this.instructor = instructor;
        this.difficulty = difficulty;
        this.category = category;
    }

    public String getInstructor() {
        return instructor;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public double relevance(User user) {
        double score = getRating();
        if (user == null) return score;

        if (user.getPreferredGenres() != null && user.getPreferredGenres().contains(category)) {
            score += 1.0;
        }

        if (user.getMinRating() > getRating()) {
            score -= 1.0;
        }

        return score;
    }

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