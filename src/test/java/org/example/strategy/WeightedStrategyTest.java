package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeightedStrategyTest {

    @Test
    void testGenreMatchAddsWeight() {
        WeightedStrategy<Book> strategy =
                new WeightedStrategy<>(Book::getGenre, 1.0, 2.0, 1.5);

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B1", "Java", 4.0, "John", "Programming");

        double score = strategy.score(book, user);

        assertEquals(6.0, score);
    }

    @Test
    void testThresholdPenaltyApplied() {
        WeightedStrategy<Book> strategy =
                new WeightedStrategy<>(Book::getGenre, 1.0, 2.0, 1.5);

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.5);

        Book book = new Book("B1", "Java", 3.5, "John", "Programming");

        double score = strategy.score(book, user);

        assertEquals(4.0, score);
    }
}
