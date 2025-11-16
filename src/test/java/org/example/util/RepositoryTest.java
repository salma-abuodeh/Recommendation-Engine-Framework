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
    void testFilter() {
        List<Item> list = repo.filter(i -> i.getRating() >= 4.7);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i -> i.getRating() >= 4.7));
    }


    @Test
    void testFilterByTitleContains() {
        List<Item> list  = repo.filterByTitleContains("AI");

        assertTrue(list.size() > 0);
        assertTrue(list.stream()
                .allMatch(i -> i.getTitle().toLowerCase().contains("ai")));
    }



    @Test
    void testFilterByMinRating() {
        List<Item> list = repo.filterByMinRating(4.5);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i -> i.getRating() >= 4.5));
    }


    @Test
    void testFilterByRatingRange() {
        List<Item> list = repo.filterByRatingRange(4.0, 4.3);

        assertTrue(list.size() > 0);
        assertTrue(list.stream().allMatch(i ->
                i.getRating() >= 4.0 && i.getRating() <= 4.3));
    }


    @Test
    void testSortByRatingDesc() {
        List<Item> sorted = repo.sortByRatingDesc();

        assertTrue(sorted.size() > 1);

        boolean isSorted =
                java.util.stream.IntStream.range(0, sorted.size() - 1)
                        .allMatch(i ->
                                sorted.get(i).getRating() >= sorted.get(i + 1).getRating()
                        );

        assertTrue(isSorted);
    }
    @Test
    void testSortByTitleAsc() {
        List<Item> sorted = repo.sortByTitleAsc();

        assertTrue(sorted.size() > 1);

        boolean isSorted =
                java.util.stream.IntStream.range(0, sorted.size() - 1)
                        .allMatch(i ->
                                sorted.get(i).getTitle()
                                        .compareTo(sorted.get(i + 1).getTitle()) <= 0
                        );

        assertTrue(isSorted, "List is not sorted in ascending title order");
    }



    @Test
    void testTopN() {
        List<Item> top = repo.topN(3);

        assertEquals(3, top.size());

        boolean sortedDesc =
                java.util.stream.IntStream.range(0, top.size() - 1)
                        .allMatch(i ->
                                top.get(i).getRating() >= top.get(i + 1).getRating()
                        );

        assertTrue(sortedDesc);

        double minTopRating = top.get(top.size() - 1).getRating();

        boolean allHigherThanOthers =
                repo.findAll().stream()
                        .filter(i -> !top.contains(i))
                        .allMatch(i -> i.getRating() <= minTopRating);

        assertTrue(allHigherThanOthers);
    }


    @Test
    void testFilterAll() {
        List<Item> list = repo.filterAll(
                i -> i.getRating() >= 4.3,
                i -> i.getTitle().toLowerCase().contains("data")
        );

        assertTrue(list.size() > 0);

        assertTrue(list.stream().allMatch(i ->
                i.getRating() >= 4.3 &&
                        i.getTitle().toLowerCase().contains("data")));
    }




}
