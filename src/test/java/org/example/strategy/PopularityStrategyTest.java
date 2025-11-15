package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PopularityStrategyTest {

    @Test
    void testPopularityExponentDefault() {
        PopularityStrategy<Book> strategy = new PopularityStrategy<>();
        Book b = new Book("1", "X", 4.0, "A", "Programming");

        assertEquals(Math.pow(4.0, 1.5), strategy.score(b, null), 0.0001);
    }

    @Test
    void testCustomExponent() {
        PopularityStrategy<Book> strategy = new PopularityStrategy<>(2.0);
        Book b = new Book("1", "X", 3.0, "A", "Programming");

        assertEquals(9.0, strategy.score(b, null), 0.0001);
    }
}
