package org.example.util;

import org.example.model.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


class ComparatorsTest {

    static List<Book> books;
    static List<Movie> movies;
    static List<Course> courses;
    static List<Item> items;

    @BeforeAll
    static void setup() throws Exception {
        Path resources = Path.of("src/main/resources");

        books = FileLoader.loadBooks(resources.resolve("books.csv"));
        movies = FileLoader.loadMovies(resources.resolve("movies.csv"));
        courses = FileLoader.loadCourses(resources.resolve("courses.csv"));


        items = new java.util.ArrayList<>();
        items.addAll(books);
        items.addAll(movies);
        items.addAll(courses);
    }


    // ITEM COMPARATORS

    @Test
    void testByTitleAsc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byTitleAsc())
                .toList();

        assertTrue(isSorted(sorted, Comparator.comparing(Item::getTitle)));
    }

    @Test
    void testByTitleDesc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byTitleDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Item::getTitle).reversed()));
    }

    @Test
    void testByRatingAsc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byRatingAsc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparingDouble(Item::getRating)));
    }

    @Test
    void testByRatingDesc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byRatingDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparingDouble(Item::getRating).reversed()));
    }

    @Test
    void testByIdAsc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byIdAsc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Item::getId)));
    }

    @Test
    void testByIdDesc() {
        List<Item> sorted = items.stream()
                .sorted(Comparators.byIdDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Item::getId).reversed()));
    }



    // BOOK COMPARATORS


    @Test
    void testByAuthorAsc() {
        List<Book> sorted = books.stream()
                .sorted(Comparators.byAuthorAsc())
                .toList();

        assertTrue(isSorted(sorted, Comparator.comparing(Book::getAuthor)));
    }

    @Test
    void testByAuthorDesc() {
        List<Book> sorted = books.stream()
                .sorted(Comparators.byAuthorDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Book::getAuthor).reversed()));
    }

    @Test
    void testByGenreAsc() {
        List<Book> sorted = books.stream()
                .sorted(Comparators.byGenreAsc())
                .toList();

        assertTrue(isSorted(sorted, Comparator.comparing(Book::getGenre)));
    }

    @Test
    void testByGenreDesc() {
        List<Book> sorted = books.stream()
                .sorted(Comparators.byGenreDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Book::getGenre).reversed()));
    }


    // MOVIE COMPARATORS

    @Test
    void testByDirectorAsc() {
        List<Movie> sorted = movies.stream()
                .sorted(Comparators.byDirectorAsc())
                .toList();

        assertTrue(isSorted(sorted, Comparator.comparing(Movie::getDirector)));
    }

    @Test
    void testByDirectorDesc() {
        List<Movie> sorted = movies.stream()
                .sorted(Comparators.byDirectorDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Movie::getDirector).reversed()));
    }

    @Test
    void testByDurationAsc() {
        List<Movie> sorted = movies.stream()
                .sorted(Comparators.byDurationAsc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparingInt(Movie::getDuration)));
    }

    @Test
    void testByDurationDesc() {
        List<Movie> sorted = movies.stream()
                .sorted(Comparators.byDurationDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparingInt(Movie::getDuration).reversed()));
    }


    // ------------------------------------------------------

    @Test
    void testByInstructorAsc() {
        List<Course> sorted = courses.stream()
                .sorted(Comparators.byInstructorAsc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Course::getInstructor)));
    }

    @Test
    void testByInstructorDesc() {
        List<Course> sorted = courses.stream()
                .sorted(Comparators.byInstructorDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Course::getInstructor).reversed()));
    }

    @Test
    void testByDifficultyAsc() {
        List<Course> sorted = courses.stream()
                .sorted(Comparators.byDifficultyAsc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Course::getDifficulty)));
    }

    @Test
    void testByDifficultyDesc() {
        List<Course> sorted = courses.stream()
                .sorted(Comparators.byDifficultyDesc())
                .toList();

        assertTrue(isSorted(sorted,
                Comparator.comparing(Course::getDifficulty).reversed()));
    }



    private <T> boolean isSorted(List<T> list, Comparator<T> comparator) {
        return java.util.stream.IntStream.range(0, list.size() - 1)
                .allMatch(i -> comparator.compare(list.get(i), list.get(i + 1)) <= 0);
    }

}