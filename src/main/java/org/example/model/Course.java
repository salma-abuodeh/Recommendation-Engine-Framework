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
        double score = 0;

        if (user.getPreferredGenres().contains(this.getCategory())) {
            score += 5;
        }

        score += this.getRating();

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