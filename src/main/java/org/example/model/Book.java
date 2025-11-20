package org.example.model;

import java.io.Serializable;

public class Book extends Item implements Serializable {

    private static final long serialVersionUID = 1L;
    private final String author;
    private final String genre;

    public Book(String id, String title, double rating, String author, String genre) {
        super(id, title, rating);
        this.author = author;
        this.genre = genre;
    }

    public String getAuthor() {
        return author;
    }
    public String getGenre() {
        return genre;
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
        return "Book{" +
                "id='" + getId() + '\'' +
                ", title='" + getTitle() + '\'' +
                ", author='" + author + '\'' +
                ", genre='" + genre + '\'' +
                ", rating=" + getRating() +
                '}';
    }


}