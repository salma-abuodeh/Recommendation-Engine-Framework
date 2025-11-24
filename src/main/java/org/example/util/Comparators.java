package org.example.util;

import org.example.model.*;

import java.util.Comparator;

/**
 * A utility class providing various {@link Comparator} implementations
 * for sorting different types of items within the application.
 * <p>
 * Includes generic comparators for all {@link Item} objects, as well as
 * specialized comparators for {@link Book}, {@link Movie}, and {@link Course}.
 * <p>
 * All comparators are provided as static methods for easy reuse.
 */
public class Comparators {

    // ============================================================
    //  ITEM — Generic Comparators
    // ============================================================

    /**
     * Returns a comparator that sorts items by title in ascending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator comparing titles alphabetically (A → Z)
     */
    public static <T extends Item> Comparator<T> byTitleAsc() {
        return Comparator.comparing(Item::getTitle);
    }

    /**
     * Returns a comparator that sorts items by title in descending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator comparing titles in reverse alphabetical order (Z → A)
     */
    public static <T extends Item> Comparator<T> byTitleDesc() {
        return Comparator.<T, String>comparing(Item::getTitle).reversed();
    }

    /**
     * Returns a comparator that sorts items by rating in ascending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator sorting from lowest to highest rating
     */
    public static <T extends Item> Comparator<T> byRatingAsc() {
        return Comparator.comparingDouble(Item::getRating);
    }

    /**
     * Returns a comparator that sorts items by rating in descending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator sorting from highest to lowest rating
     */
    public static <T extends Item> Comparator<T> byRatingDesc() {
        return Comparator.<T, Double>comparing(Item::getRating).reversed();
    }

    /**
     * Returns a comparator that sorts items by their ID in ascending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator sorting IDs from smallest to largest
     */
    public static <T extends Item> Comparator<T> byIdAsc() {
        return Comparator.comparing(Item::getId);
    }

    /**
     * Returns a comparator that sorts items by their ID in descending order.
     *
     * @param <T> a type extending {@link Item}
     * @return a comparator sorting IDs from largest to smallest
     */
    public static <T extends Item> Comparator<T> byIdDesc() {
        return Comparator.<T, String>comparing(Item::getId).reversed();
    }


    // ============================================================
    //  BOOK — Book-specific Comparators
    // ============================================================

    /**
     * Returns a comparator that sorts books by author name in ascending order.
     *
     * @return comparator sorting authors alphabetically (A → Z)
     */
    public static Comparator<Book> byAuthorAsc() {
        return Comparator.comparing(Book::getAuthor);
    }

    /**
     * Returns a comparator that sorts books by author name in descending order.
     *
     * @return comparator sorting authors in reverse order (Z → A)
     */
    public static Comparator<Book> byAuthorDesc() {
        return Comparator.comparing(Book::getAuthor).reversed();
    }

    /**
     * Returns a comparator that sorts books by genre in ascending order.
     *
     * @return comparator sorting genres alphabetically
     */
    public static Comparator<Book> byGenreAsc() {
        return Comparator.comparing(Book::getGenre);
    }

    /**
     * Returns a comparator that sorts books by genre in descending order.
     *
     * @return comparator sorting genres in reverse alphabetical order
     */
    public static Comparator<Book> byGenreDesc() {
        return Comparator.comparing(Book::getGenre).reversed();
    }


    // ============================================================
    //  MOVIE — Movie-specific Comparators
    // ============================================================

    /**
     * Returns a comparator that sorts movies by director name in ascending order.
     *
     * @return comparator sorting directors alphabetically
     */
    public static Comparator<Movie> byDirectorAsc() {
        return Comparator.comparing(Movie::getDirector);
    }

    /**
     * Returns a comparator that sorts movies by director name in descending order.
     *
     * @return comparator sorting directors in reverse alphabetical order
     */
    public static Comparator<Movie> byDirectorDesc() {
        return Comparator.comparing(Movie::getDirector).reversed();
    }

    /**
     * Returns a comparator that sorts movies by duration in ascending order.
     *
     * @return comparator sorting by shortest duration first
     */
    public static Comparator<Movie> byDurationAsc() {
        return Comparator.comparingInt(Movie::getDuration);
    }

    /**
     * Returns a comparator that sorts movies by duration in descending order.
     *
     * @return comparator sorting by longest duration first
     */
    public static Comparator<Movie> byDurationDesc() {
        return Comparator.comparingInt(Movie::getDuration).reversed();
    }


    // ============================================================
    //  COURSE — Course-specific Comparators
    // ============================================================

    /**
     * Returns a comparator that sorts courses by instructor name in ascending order.
     *
     * @return comparator sorting instructors alphabetically
     */
    public static Comparator<Course> byInstructorAsc() {
        return Comparator.comparing(Course::getInstructor);
    }

    /**
     * Returns a comparator that sorts courses by instructor name in descending order.
     *
     * @return comparator sorting instructors in reverse order
     */
    public static Comparator<Course> byInstructorDesc() {
        return Comparator.comparing(Course::getInstructor).reversed();
    }

    /**
     * Returns a comparator that sorts courses by difficulty level in ascending order.
     *
     * @return comparator sorting difficulties alphabetically (e.g., Beginner → Intermediate → Advanced)
     */
    public static Comparator<Course> byDifficultyAsc() {
        return Comparator.comparing(Course::getDifficulty);
    }

    /**
     * Returns a comparator that sorts courses by difficulty level in descending order.
     *
     * @return comparator sorting difficulties in reverse order
     */
    public static Comparator<Course> byDifficultyDesc() {
        return Comparator.comparing(Course::getDifficulty).reversed();
    }
}
