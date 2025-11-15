package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BalancedStrategyTest {

    @Test
    void testGenreMatchAndPassBonus() {
        BalancedStrategy<Book> strategy =
                new BalancedStrategy<>(Book::getGenre, 1.0, 0.5, -0.5, true);

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B1", "Java", 4.5, "John", "Programming");

        double score = strategy.score(book, user);

        assertEquals(5.0, score);
    }

    @Test
    void testFailPenaltyApplied() {
        BalancedStrategy<Book> strategy =
                new BalancedStrategy<>(Book::getGenre, 1.0, 0.5, -0.5, true);

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.5);

        Book book = new Book("B1", "Java", 3.5, "John", "Programming");

        double score = strategy.score(book, user);

        assertEquals(4.0, score);
    }

    @Test
    void testClampDisabledAllowsHigherScores() {
        BalancedStrategy<Book> strategy =
                new BalancedStrategy<>(Book::getGenre, 2.0, 2.0, -1.0, false);

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 3.0);

        Book book = new Book("B1", "Java", 5.0, "John", "Programming");

        double score = strategy.score(book, user);

        assertEquals(9.0, score);
    }
}
