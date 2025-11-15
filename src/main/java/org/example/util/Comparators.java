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



}

