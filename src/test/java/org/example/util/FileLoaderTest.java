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
        assertEquals("\"Andrew Hunt|David Thomas\"" , b.getAuthor());
        assertEquals("Programming", b.getGenre());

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
        assertEquals(4.6 ,m.getRating());
        assertEquals("Christopher Nolan", m.getDirector());
        assertEquals("Sci-Fi", m.getGenre());

    }
    @Test
    void testLoadCourses() throws Exception {
        Path path = resources.resolve("courses.csv");

        List<Course> courses = FileLoader.loadCourses(path);

        assertNotNull(courses);
        assertFalse(courses.isEmpty());
        assertEquals(20, courses.size());

        Course c = courses.get(4);
        assertEquals("C005", c.getId());
        assertEquals("Cloud Computing Foundations", c.getTitle());
        assertEquals(4.4 ,c.getRating());
        assertEquals("Ian Goodfellow", c.getInstructor());
        assertEquals("Intermediate", c.getDifficulty());
        assertEquals("Cloud", c.getCategory());
    }


    @Test
    void testLoadUsers() throws Exception {
        Path path = resources.resolve("users.csv");

        List<User> users = FileLoader.loadUsers(path);

        assertNotNull(users);
        assertFalse(users.isEmpty());
        assertEquals(10, users.size());

        User u = users.get(0);
        assertEquals("U001", u.getId());
        assertEquals("Salma Mahmoud", u.getName());
        assertTrue(u.getPreferredGenres().contains("AI"));
        assertEquals(4.2, u.getMinRating());
    }





}