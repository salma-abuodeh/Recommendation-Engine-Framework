package org.example.util;

import org.example.model.Book;
import org.example.model.Item;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AggregatesTest {

    // Helper items
    List<Item> items = List.of(
            new Book("B001", "Book A", 4.5, "Author A", "Programming"),
            new Book("B002", "Book B", 3.0, "Author B", "Classic"),
            new Book("B003", "Book C", 5.0, "Author C", "Sci-Fi")
    );

    // ---------------------------------------------------------
    @Test
    void testAverageRating() {
        double avg = Aggregates.averageRating(items);

        // (4.5 + 3.0 + 5.0) / 3 = 4.166
        assertEquals((4.5 + 3.0 + 5.0) / 3, avg);
    }

    // ---------------------------------------------------------
    @Test
    void testAverageRating_EmptyList() {
        double avg = Aggregates.averageRating(List.of());

        assertEquals(0.0, avg);
    }
    // ---------------------------------------------------------
    @Test
    void testMaxRating() {
        double max = Aggregates.maxRating(items);

        assertEquals(5.0, max);
    }

    @Test
    void testMaxRating_EmptyList() {
        double max = Aggregates.maxRating(List.of());

        assertEquals(0.0, max);
    }
    // ---------------------------------------------------------
    @Test
    void testMinRating() {
        double min = Aggregates.minRating(items);

        assertEquals(3.0, min);
    }

    @Test
    void testMinRating_EmptyList() {
        double min = Aggregates.minRating(List.of());

        assertEquals(0.0, min);
    }



}
