package org.example.service;

import org.example.model.*;
import org.example.util.FileLoader;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.nio.file.Path;
import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class RecommenderTest {

    private Recommender<Book> recommender;
    private List<Book> books;
    private List<Movie> movies;
    private List<Course> courses;
    private List<User> users;
    private User user;

    @BeforeEach
    void setUp() throws Exception {
        recommender = new Recommender<>();

        books = FileLoader.loadBooks(Path.of("src/main/resources/books.csv"));
        movies = FileLoader.loadMovies(Path.of("src/main/resources/movies.csv"));
        courses = FileLoader.loadCourses(Path.of("src/main/resources/courses.csv"));
        users = FileLoader.loadUsers(Path.of("src/main/resources/users.csv"));

        user = users.get(0);
    }

    @Test
    void testRecommend() {
        Predicate<Book> filter = b -> b.getRating() >= user.getMinRating();
        List<Book> recommendations = recommender.recommend(user, books, filter, 3);

        assertNotNull(recommendations);
        assertTrue(recommendations.size() <= 3);
        assertTrue(recommendations.get(0).getRating() >= recommendations.get(1).getRating());
    }

    @Test
    void testAverageRatingByCategory() {
        Map<String, Double> averages = recommender.averageRatingByCategory(books, Book::getGenre);
        assertFalse(averages.isEmpty());
        averages.values().forEach(avg -> assertTrue(avg >= 0));
    }

    @Test
    void testSummarizeRatings() {
        var stats = recommender.summarizeRatings(books);
        assertEquals(books.size(), stats.getCount());
        assertTrue(stats.getAverage() >= 0);
    }

    @Test
    void testDiversityScore() {
        long uniqueGenres = recommender.diversityScore(books, Book::getGenre);
        assertTrue(uniqueGenres >= 1);
    }

    @Test
    void testPartitionByRating() {
        Map<Boolean, List<Book>> partition = recommender.partitionByRating(books, user.getMinRating());
        assertTrue(partition.get(true).stream().allMatch(b -> b.getRating() >= user.getMinRating()));
    }

    @Test
    void testMedianRating() {
        double median = recommender.medianRating(books);
        assertTrue(median >= 0 && median <= 5);
    }

    @Test
    void testCompareSequentialAndParallel() {
        assertDoesNotThrow(() -> recommender.compareSequentialAndParallel(books, user));
    }

    @Test
    void testParallelRatingSum() {
        double expected = books.stream().mapToDouble(Book::getRating).sum();
        double actual = recommender.parallelRatingSum(books);

        assertEquals(expected, actual, 0.0001);
    }


    static Stream<Arguments> provideItemSources() throws Exception {
        List<Book> books = FileLoader.loadBooks(Path.of("src/main/resources/books.csv"));
        List<Movie> movies = FileLoader.loadMovies(Path.of("src/main/resources/movies.csv"));
        List<Course> courses = FileLoader.loadCourses(Path.of("src/main/resources/courses.csv"));

        return Stream.of(
                Arguments.of(books, (Function<Book, String>) Book::getGenre),
                Arguments.of(movies, (Function<Movie, String>) Movie::getGenre),
                Arguments.of(courses, (Function<Course, String>) Course::getCategory)
        );
    }

    @ParameterizedTest
    @MethodSource("provideItemSources")
    <T extends Item> void parameterizedDiversityTest(List<T> items, Function<T, String> categoryFn) {
        Recommender<T> rec = new Recommender<>();
        long unique = rec.diversityScore(items, categoryFn);

        assertTrue(unique >= 1);
        assertTrue(unique <= items.size());
    }

    @ParameterizedTest
    @MethodSource("provideItemSources")
    <T extends Item> void parameterizedMedianTest(List<T> items, Function<T, String> fn) {
        Recommender<T> rec = new Recommender<>();
        double median = rec.medianRating(items);

        assertTrue(median >= 0 && median <= 5);
    }

    @ParameterizedTest
    @MethodSource("provideItemSources")
    <T extends Item> void parameterizedSummaryTest(List<T> items, Function<T, String> fn) {
        Recommender<T> rec = new Recommender<>();
        DoubleSummaryStatistics stats = rec.summarizeRatings(items);

        assertEquals(items.size(), stats.getCount());
    }

    @ParameterizedTest
    @MethodSource("provideItemSources")
    <T extends Item> void parameterizedCategoryAveragesTest(List<T> items, Function<T, String> categoryFn) {
        Recommender<T> rec = new Recommender<>();
        Map<String, Double> avgMap = rec.averageRatingByCategory(items, categoryFn);

        assertFalse(avgMap.isEmpty());
    }
}
