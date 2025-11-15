package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RatingBasedStrategyTest {

    @Test
    void testScoreReturnsRating() {
        RatingBasedStrategy<Book> strategy = new RatingBasedStrategy<>();
        Book book = new Book("B1", "Java", 4.7, "John", "Programming");

        double result = strategy.score(book, null);

        assertEquals(4.7, result);
    }
}
