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


}
