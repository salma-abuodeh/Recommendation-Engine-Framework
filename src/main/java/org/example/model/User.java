package org.example.model;

import java.util.List;

public class User {

    private String id;
    private String name;
    private List<String> preferredGenres;
    private double minRating;

    public User(String id, String name, List<String> preferredGenres, double minRating) {
        this.id = id;
        this.name = name;
        this.preferredGenres = preferredGenres;
        this.minRating = minRating;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getPreferredGenres() { return preferredGenres; }
    public double getMinRating() { return minRating; }

    @Override
    public String toString() {
        return ("id=" + id + ", name='" + name + "', genres=" + preferredGenres + ", minRating=" + minRating);
    }
}
