package org.example.model;

import java.io.Serializable;

/**
 * Represents a Book item with an author and genre.
 * Extends {@link Item} and includes additional metadata specific to books.
 * Implements {@link Serializable} to allow object persistence.
 */
public class Book extends Item implements Serializable {

    /** Serialization identifier for maintaining version compatibility. */
    private static final long serialVersionUID = 1L;

    /** The author of the book. */
    private final String author;

    /** The literary genre of the book. */
    private final String genre;

    /**
     * Constructs a new Book instance.
     *
     * @param id      the unique identifier of the book
     * @param title   the book’s title
     * @param rating  the numeric user or system rating for the book
     * @param author  the book’s author
     * @param genre   the genre to which the book belongs
     */
    public Book(String id, String title, double rating, String author, String genre) {
        super(id, title, rating);
        this.author = author;
        this.genre = genre;
    }

    /**
     * Returns the author of the book.
     *
     * @return the author's name
     */
    public String getAuthor() {
        return author;
    }

    /**
     * Returns the genre of the book.
     *
     * @return the book’s genre
     */
    public String getGenre() {
        return genre;
    }

    /**
     * Computes a relevance score for the book based on the provided user’s preferences.
     * A bonus score is added if the book's genre matches one of the user's preferred genres.
     * The book's rating is always added to the final score.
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
     * Returns a string representation of the book, including id, title,
     * author, genre, and rating.
     *
     * @return a formatted string describing the book
     */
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
