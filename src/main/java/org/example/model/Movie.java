package org.example.model;

import java.io.Serializable;

public class Movie extends Item implements Serializable {

    private static final long serialVersionUID = 1L;
    private String director;
    private int duration; // in minutes
    private String genre;

    public Movie(String id, String title, String director, String genre, int duration, double rating) {
        super(id, title, rating);
        this.director = director;
        this.genre = genre;
        this.duration = duration;
    }


    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }



    @Override
    public double relevance(User user) {
        double score = 0;
        if (user.getPreferredGenres().contains(this.getGenre())) {
            score += 5;
        }
        score += this.getRating();

        return score;
    }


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