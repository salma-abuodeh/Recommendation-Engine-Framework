package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RelevanceStrategyTest {

    @Test
    void testCallsItemRelevance() {
        RelevanceStrategy<Book> strategy = new RelevanceStrategy<>();

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B1", "Java", 4.2, "John", "Programming");

        double expected = book.relevance(user);

        assertEquals(expected, strategy.score(book, user));
    }
}
