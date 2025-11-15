package org.example.util;

import org.example.model.*;

import java.util.Comparator;

public class Comparators {


    //  ITEM — Generic Comparators


    public static <T extends Item> Comparator<T> byTitleAsc() {
        return Comparator.comparing(Item::getTitle);
    }

    public static <T extends Item> Comparator<T> byTitleDesc() {
        return Comparator.<T, String>comparing(Item::getTitle).reversed();
    }

    public static <T extends Item> Comparator<T> byRatingAsc() {
        return Comparator.comparingDouble(Item::getRating);
    }

    public static <T extends Item> Comparator<T> byRatingDesc() {
        return Comparator.<T, Double>comparing(Item::getRating).reversed();
    }

    public static <T extends Item> Comparator<T> byIdAsc() {
        return Comparator.comparing(Item::getId);
    }

    public static <T extends Item> Comparator<T> byIdDesc() {
        return Comparator.<T, String>comparing(Item::getId).reversed();
    }
    //  BOOK — Book-specific Comparators


    public static Comparator<Book> byAuthorAsc() {
        return Comparator.comparing(Book::getAuthor);
    }

    public static Comparator<Book> byAuthorDesc() {
        return Comparator.comparing(Book::getAuthor).reversed();
    }

    public static Comparator<Book> byGenreAsc() {
        return Comparator.comparing(Book::getGenre);
    }

    public static Comparator<Book> byGenreDesc() {
        return Comparator.comparing(Book::getGenre).reversed();
    }


    //  MOVIE — Movie-specific Comparators


    public static Comparator<Movie> byDirectorAsc() {
        return Comparator.comparing(Movie::getDirector);
    }

    public static Comparator<Movie> byDirectorDesc() {
        return Comparator.comparing(Movie::getDirector).reversed();
    }

    public static Comparator<Movie> byDurationAsc() {
        return Comparator.comparingInt(Movie::getDuration);
    }

    public static Comparator<Movie> byDurationDesc() {
        return Comparator.comparingInt(Movie::getDuration).reversed();
    }



    //  COURSE — Course-specific Comparators


    public static Comparator<Course> byInstructorAsc() {
        return Comparator.comparing(Course::getInstructor);
    }

    public static Comparator<Course> byInstructorDesc() {
        return Comparator.comparing(Course::getInstructor).reversed();
    }

    public static Comparator<Course> byDifficultyAsc() {
        return Comparator.comparing(Course::getDifficulty);
    }

    public static Comparator<Course> byDifficultyDesc() {
        return Comparator.comparing(Course::getDifficulty).reversed();
    }

}

