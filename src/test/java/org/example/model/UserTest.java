package org.example.model;

import org.example.util.FileLoader;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    static Path resources;

    @BeforeAll
    static void setup() {
        resources = Path.of("src/main/resources");
    }

    @Test
    void testLoadUsers_FromCSV() throws Exception {

        Path path = resources.resolve("users.csv");

        List<User> users = FileLoader.loadUsers(path);

        assertNotNull(users);
        assertFalse(users.isEmpty());

        assertEquals(10, users.size());

        User u = users.get(0);

        assertEquals("U001", u.getId());
        assertEquals("Salma Mahmoud", u.getName());

        assertTrue(u.getPreferredGenres().contains("AI"));

        assertEquals(4.0, u.getMinRating());
    }

    @Test
    void testUserToString_FromCSV() throws Exception {

        Path path = resources.resolve("users.csv");
        List<User> users = FileLoader.loadUsers(path);

        User u = users.get(1);

        String out = u.toString();

        assertTrue(out.contains("U002"));
        assertTrue(out.contains("Omar Khalil"));
        assertTrue(out.contains("Drama"));
        assertTrue(out.contains("Crime"));
        assertTrue(out.contains("Romance"));

        assertTrue(out.contains("3.5"));
    }

    @Test
    void testPreferredGenresParsing() throws Exception {

        Path path = resources.resolve("users.csv");
        List<User> users = FileLoader.loadUsers(path);

        User u = users.get(2);

        assertTrue(u.getPreferredGenres().contains("Classic"));
        assertTrue(u.getPreferredGenres().contains("Behavioral Science"));
        assertTrue(u.getPreferredGenres().contains("Business"));

        assertEquals(4, u.getPreferredGenres().size());
    }

    @Test
    void testMinRating_FromCSV() throws Exception {

        Path path = resources.resolve("users.csv");
        List<User> users = FileLoader.loadUsers(path);

        User u = users.get(5);

        assertEquals(4.0, u.getMinRating());
    }
}
