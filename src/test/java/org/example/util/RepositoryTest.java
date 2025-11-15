package org.example.util;

import org.example.model.Book;
import org.example.model.Course;
import org.example.model.Item;
import org.example.model.Movie;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryTest {

    private Repository<Item> repo;

    private List<Book> books;
    private List<Movie> movies;
    private List<Course> courses;

    Path resources = Path.of("src/main/resources");

    @BeforeEach
    void setUp() throws Exception {
        repo = new Repository<>();

        books = FileLoader.loadBooks(resources.resolve("books.csv"));
        movies = FileLoader.loadMovies(resources.resolve("movies.csv"));
        courses = FileLoader.loadCourses(resources.resolve("courses.csv"));

        repo.addAll(books);
        repo.addAll(movies);
        repo.addAll(courses);
    }


    @Test
    void testAdd() {
        int before = repo.findAll().size();

        Book b = new Book("B999", "Test Book", 4.5, "Tester", "AI");
        repo.add(b);

        int after = repo.findAll().size();
        assertEquals(before + 1, after);
    }


    @Test
    void testAddAll() {
        Repository<Item> r = new Repository<>();
        r.addAll(books);

        assertEquals(20, r.findAll().size());
    }


    @Test
    void testFindById() {
        var item = repo.findById("B001");

        assertTrue(item.isPresent());
        assertEquals("B001", item.get().getId());
    }


    @Test
    void testFindAll() {
        var all = repo.findAll();
        assertEquals(60, all.size()); // 20 books + 20 movies + 20 courses
    }


    @Test
    void testFilter() {
        var list = repo.filter(i -> i.getRating() >= 4.7);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i -> i.getRating() >= 4.7));
    }


    @Test
    void testFilterByTitleContains() {
        var list = repo.filterByTitleContains("AI");

        assertTrue(list.size() > 0);
        assertTrue(list.stream()
                .allMatch(i -> i.getTitle().toLowerCase().contains("ai")));
    }


    @Test
    void testFilterByMinRating() {
        var list = repo.filterByMinRating(4.5);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i -> i.getRating() >= 4.5));
    }


    @Test
    void testFilterByRatingRange() {
        var list = repo.filterByRatingRange(4.0, 4.3);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i ->
                i.getRating() >= 4.0 && i.getRating() <= 4.3));
    }


    @Test
    void testSortByRatingDesc() {
        var sorted = repo.sortByRatingDesc();

        assertTrue(sorted.size() > 1);
        assertTrue(sorted.get(0).getRating() >= sorted.get(1).getRating());
    }


    @Test
    void testSortByTitleAsc() {
        var sorted = repo.sortByTitleAsc();

        String first = sorted.get(0).getTitle();
        String second = sorted.get(1).getTitle();

        assertTrue(first.compareTo(second) <= 0);
    }


    @Test
    void testTopN() {
        var top = repo.topN(3);

        assertEquals(3, top.size());
        assertTrue(top.get(0).getRating() >= top.get(1).getRating());
    }


    @Test
    void testFilterAll() {
        var list = repo.filterAll(
                i -> i.getRating() >= 4.3,
                i -> i.getTitle().toLowerCase().contains("data")
        );

        assertTrue(list.size() > 0);

        assertTrue(list.stream().allMatch(i ->
                i.getRating() >= 4.3 &&
                        i.getTitle().toLowerCase().contains("data")));
    }
}
