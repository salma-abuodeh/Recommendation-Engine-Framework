package org.example.model;

public class Movie extends Item {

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

    // Relevance score based on user's preferences
    @Override
    public double relevance(User user) {
         double base = getRating();
        if(user == null)
            return base;
        if (user.getPreferredGenres().contains(genre)) {
            base *= 1.2; // boost if user's preferred genre
        }
        if (getRating() < user.getMinRating()) {
            base *= 0.8; // reduce if rating below threshold
        }
        return base;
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