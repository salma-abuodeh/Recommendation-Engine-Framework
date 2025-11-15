package org.example.util;

import org.example.model.*;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileLoaderTest {

    private final Path resources = Path.of("src/main/resources");


    @Test
    void testLoadBooks() throws Exception {
        Path path = resources.resolve("books.csv");

        List<Book> books = FileLoader.loadBooks(path);

        assertNotNull(books);
        assertFalse(books.isEmpty());
        assertEquals(20, books.size());

        Book b = books.get(0);
        assertEquals("B001", b.getId());
        assertEquals("The Pragmatic Programmer", b.getTitle());
        assertEquals(4.8, b.getRating());
    }


    @Test
    void testLoadMovies() throws Exception {
        Path path = resources.resolve("movies.csv");

        List<Movie> movies = FileLoader.loadMovies(path);

        assertNotNull(movies);
        assertFalse(movies.isEmpty());
        assertEquals(20, movies.size());

        Movie m = movies.get(3);
        assertEquals("M004", m.getId());
        assertEquals("Interstellar", m.getTitle());
        assertEquals("Christopher Nolan", m.getDirector());
        assertEquals("Sci-Fi", m.getGenre());

    }






}