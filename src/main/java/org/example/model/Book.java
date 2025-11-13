package org.example.model;

public class Book extends Item {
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
        double score = getRating();
        if (user == null) return score;

        if (user.getPreferredGenres() != null &&
                user.getPreferredGenres().contains(genre)) {
            score += 1.0;
        }

        if (user.getMinRating() > getRating()) {
            score -= 1.0;
        }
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