package org.example.model;

import org.example.util.FileLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MovieTest {

    static Path resources;

    @BeforeAll
    static void setup() {
        resources = Path.of("src/main/resources");
    }

    @Test
    void testLoadMovies_FromCSV() throws Exception {

        Path path = resources.resolve("movies.csv");
        List<Movie> movies = FileLoader.loadMovies(path);

        assertNotNull(movies);
        assertFalse(movies.isEmpty());

        // FIX: your CSV contains 50 movies, not 20
        assertEquals(50, movies.size());

        Movie m = movies.get(0);

        assertEquals("M001", m.getId());
        assertEquals("Inception", m.getTitle());
        assertEquals("Christopher Nolan", m.getDirector());
        assertEquals("Sci-Fi", m.getGenre());
        assertEquals(148, m.getDuration());
        assertEquals(4.8, m.getRating());
    }

    @Test
    void testMovieToString_FromCSV() throws Exception {

        Path path = resources.resolve("movies.csv");
        List<Movie> movies = FileLoader.loadMovies(path);

        Movie m = movies.get(1);

        String out = m.toString();

        assertTrue(out.contains("M002"));
        assertTrue(out.contains("The Matrix"));
        assertTrue(out.contains("Wachowski"));
        assertTrue(out.contains("Sci-Fi"));
        assertTrue(out.contains("136"));
        assertTrue(out.contains("4.7"));
    }

    @Test
    void testRelevance_UserPreferredGenreBoost() throws Exception {

        Path path = resources.resolve("movies.csv");
        List<Movie> movies = FileLoader.loadMovies(path);

        Movie m = movies.get(0);

        User user = new User(
                "U900",
                "Mohammad",
                List.of("Sci-Fi", "Action"),
                3.0
        );

        double score = m.relevance(user);


        assertEquals(9.8, score);
    }

    @Test
    void testRelevance_UserMinRatingHigher() throws Exception {

        Path path = resources.resolve("movies.csv");
        List<Movie> movies = FileLoader.loadMovies(path);

        Movie m = movies.get(9);

        User user = new User(
                "U901",
                "Salma",
                List.of("Romance"),
                4.5
        );

        double score = m.relevance(user);

        assertEquals(m.getRating(), score);
    }

    @Test
    void testRelevance_NoUser_FromCSV() throws Exception {

        Path path = resources.resolve("movies.csv");
        List<Movie> movies = FileLoader.loadMovies(path);

        Movie m = movies.get(5);

        assertThrows(NullPointerException.class, () -> m.relevance(null));
    }

}
