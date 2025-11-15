package org.example.strategy;

import org.example.model.Book;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class WeightedCompositeScoringStrategyTest {

    @Test
    void testWeightedCombination() {
        RatingBasedStrategy<Book> rating = new RatingBasedStrategy<>();
        PopularityStrategy<Book> popularity = new PopularityStrategy<>(2.0);

        WeightedCompositeScoringStrategy<Book> composite =
                new WeightedCompositeScoringStrategy<>(Map.of(
                        rating, 1.0,
                        popularity, 1.0
                ));

        User user = new User("1", "Salma",
                java.util.List.of("Programming"), 4.0);

        Book book = new Book("B1", "Java", 3.0, "John", "Programming");

        assertEquals(6.0, composite.score(book, user), 0.0001);
    }

    @Test
    void testRejectsZeroWeight() {
        assertThrows(IllegalArgumentException.class, () ->
                new WeightedCompositeScoringStrategy<Book>(
                        Map.of(new RatingBasedStrategy<>(), 0.0)
                ));
    }
}
