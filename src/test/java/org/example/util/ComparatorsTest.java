package org.example.util;

import org.example.model.*;
import org.junit.jupiter.api.BeforeAll;


import java.nio.file.Path;

import java.util.List;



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



}