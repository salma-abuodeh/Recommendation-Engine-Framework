package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenreFocusedStrategyTest {

    @Test
    void testGenreMatchBoost() {
        GenreFocusedStrategy<Book> strategy =
                new GenreFocusedStrategy<>(Book::getGenre, 2.0, 0.0);

        User user = new User("U1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B1", "Clean Code", 5.0, "Robert", "Programming");

        double score = strategy.score(book, user);

        assertEquals(10.0, score);
    }

    @Test
    void testNonMatchingGenreGetsFallback() {
        GenreFocusedStrategy<Book> strategy =
                new GenreFocusedStrategy<>(Book::getGenre, 2.0, -1.0);

        User user = new User("U1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B2", "Design", 4.0, "A", "Design");

        assertEquals(-1.0, strategy.score(book, user));
    }
}
