package org.example.service;

import org.example.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.util.function.Predicate;
import static org.junit.jupiter.api.Assertions.*;

class RecommenderTest {

    private Recommender<Book> recommender;
    private List<Book> books;
    private User user;

    @BeforeEach
    void setUp() {
        recommender = new Recommender<>();

        books = List.of(
                new Book("B1", "Java Fundamentals", 4.5, "John Doe", "Programming"),
                new Book("B2", "Clean Code", 4.9, "Robert C. Martin", "Programming"),
                new Book("B3", "Design Patterns", 4.7, "Gamma et al.", "Software Design"),
                new Book("B4", "UI/UX Basics", 3.8, "Jane Smith", "Design"),
                new Book("B5", "Advanced Java", 4.2, "John Doe", "Programming")
        );

        user = new User("1", "Salma", List.of("Programming", "Software Design"), 4.0);
    }

    @Test
    void testRecommend() {
        Predicate<Book> filter = b -> b.getRating() >= 4.0;
        List<Book> recommendations = recommender.recommend(user, books, filter, 3);

        assertNotNull(recommendations);
        assertTrue(recommendations.size() <= 3);
        assertTrue(recommendations.get(0).getRating() >= recommendations.get(1).getRating());
    }

    @Test
    void testAverageRatingByCategory() {
        Map<String, Double> averages = recommender.averageRatingByCategory(books, Book::getGenre);
        assertEquals(3, averages.size());
        assertTrue(averages.get("Programming") > 4.0);
    }

    @Test
    void testSummarizeRatings() {
        var stats = recommender.summarizeRatings(books);
        assertEquals(5, stats.getCount());
        assertTrue(stats.getAverage() > 4.0);
    }

    @Test
    void testDiversityScore() {
        long uniqueGenres = recommender.diversityScore(books, Book::getGenre);
        assertEquals(3, uniqueGenres);
    }

    @Test
    void testPartitionByRating() {
        Map<Boolean, List<Book>> partition = recommender.partitionByRating(books, 4.0);
        assertTrue(partition.get(true).stream().allMatch(b -> b.getRating() >= 4.0));
    }

    @Test
    void testMedianRating() {
        double median = recommender.medianRating(books);
        assertEquals(4.5, median, 0.01);
    }

    @Test
    void testCompareSequentialAndParallel() {
        assertDoesNotThrow(() -> recommender.compareSequentialAndParallel(books, user));
    }

    @Test
    void testParallelRatingSum() {
        double expected = books.stream()
                .mapToDouble(Book::getRating)
                .sum();

        double actual = recommender.parallelRatingSum(books);

        assertEquals(expected, actual, 0.0001);
    }

}
