package org.example.model;

import org.example.util.FileLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    static Path resources;

    @BeforeAll
    static void setup() {
        resources = Path.of("src/main/resources");
    }

    @Test
    void testLoadBooks_FromCSV() throws Exception {

        Path path = resources.resolve("books.csv");

        List<Book> books = FileLoader.loadBooks(path);

        assertNotNull(books);
        assertFalse(books.isEmpty());
        assertEquals(20, books.size());

        // Test specific book: B001
        Book b = books.get(0);

        assertEquals("B001", b.getId());
        assertEquals("The Pragmatic Programmer", b.getTitle());
        assertEquals(4.8, b.getRating());
        assertEquals("Andrew Hunt|David Thomas", b.getAuthor());
        assertEquals("Programming", b.getGenre());
    }

    @Test
    void testBookToString_FromCSV() throws Exception {

        Path path = resources.resolve("books.csv");
        List<Book> books = FileLoader.loadBooks(path);

        Book b = books.get(1); // B002

        String out = b.toString();

        assertTrue(out.contains("B002"));
        assertTrue(out.contains("Effective Java"));
        assertTrue(out.contains("Joshua Bloch"));
        assertTrue(out.contains("Programming"));
        assertTrue(out.contains("4.9"));
    }
    @Test
    void testRelevance_UserPreferredGenreBoost() throws Exception {

        Path path = resources.resolve("books.csv");
        List<Book> books = FileLoader.loadBooks(path);

        Book b = books.get(0); // genre = Programming

        User user = new User(
                "U200",
                "Mohammad",
                List.of("Programming", "AI"),
                3.0
        );

        double score = b.relevance(user);


        assertEquals(5.8, score);
    }

    @Test
    void testRelevance_UserMinRatingHigher() throws Exception {

        Path path = resources.resolve("books.csv");
        List<Book> books = FileLoader.loadBooks(path);

        Book b = books.get(7);

        User user = new User(
                "U201",
                "Salma",
                List.of("History"),
                4.5
        );

        double score = b.relevance(user);


        assertEquals(b.getRating() - 1.0, score);
    }
    @Test
    void testRelevance_NoUser_FromCSV() throws Exception {

        Path path = resources.resolve("books.csv");
        List<Book> books = FileLoader.loadBooks(path);

        Book b = books.get(10);

        double score = b.relevance(null);

        assertEquals(b.getRating(), score);
    }

}
