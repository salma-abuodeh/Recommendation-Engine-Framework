package org.example.util;

import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    UserRepository repo;
    User u1, u2, u3;

    @BeforeEach
    void setup() {
        repo = new UserRepository();

        u1 = new User("U001", "Mohammad", List.of("AI", "Programming"), 4.0);
        u2 = new User("U002", "Hussein", List.of("Drama", "Romance"), 3.5);
        u3 = new User("U003", "Salma", List.of("Programming", "Web"), 4.5);


        repo.addAll(List.of(u1, u2, u3));
    }

    // ----------------------------------------------------------
    @Test
    void testAdd() {
        UserRepository repository = new UserRepository();
        repository.add(u1);

        List<User> users = repository.findAll();
        assertEquals(1, users.size());
        assertEquals("Mohammad", users.get(0).getName());
    }
    // ----------------------------------------------------------
    @Test
    void testAddAll() {
        UserRepository repository = new UserRepository();
        repository.addAll(List.of(u1, u2));

        assertEquals(2, repository.findAll().size());
    }

    // ----------------------------------------------------------
    @Test
    void testFindAll() {
        List<User> all = repo.findAll();

        assertEquals(3, all.size());
        assertTrue(all.contains(u1));
        assertTrue(all.contains(u2));
        assertTrue(all.contains(u3));
    }

    // ----------------------------------------------------------
    @Test
    void testFilterByNameStartsWith() {
        List<User> result = repo.filterByNameStartsWith("Mo");

        assertEquals(1, result.size());
        assertEquals("Mohammad", result.get(0).getName());
    }

    // ----------------------------------------------------------
    @Test
    void testFilterByPreferredGenre() {
        List<User> result = repo.filterByPreferredGenre("Programming");

        assertEquals(2, result.size());
        assertTrue(result.contains(u1));
        assertTrue(result.contains(u3));
    }
    // ----------------------------------------------------------
    @Test
    void testFilterByMinRating() {
        List<User> result = repo.filterByMinRating(4.0);

        assertEquals(2, result.size());
        assertTrue(result.contains(u1));
        assertTrue(result.contains(u3));
    }
    // ----------------------------------------------------------
    @Test
    void testFindById() {
        User result = repo.findById("U002");

        assertNotNull(result);
        assertEquals("Hussein", result.getName());
    }

    @Test
    void testFindById_NotFound() {
        User result = repo.findById("U999");

        assertNull(result);
    }


}
