package org.example.util;

import org.example.model.Book;
import org.example.model.Course;
import org.example.model.Movie;
import org.example.model.User;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class FileWriterTest {




    @Test
    void testWriteReport_Books() throws Exception {

        Path temp = Path.of("target/test-output/filewriter/test_report_books.txt");
        Files.createDirectories(temp.getParent());

        List<Book> books = List.of(
                new Book("B001", "Clean Code", 4.7, "Robert C. Martin", "Programming"),
                new Book("B002", "Refactoring", 4.5, "Martin Fowler", "Software Engineering")
        );

        FileWriter.writeReport(temp, "user-book", books);

        List<String> lines = Files.readAllLines(temp);

        assertFalse(lines.isEmpty());
        assertEquals("Recommendations for user user-book", lines.get(0));
        assertTrue(lines.get(1).contains("Clean Code"));
        assertTrue(lines.get(2).contains("Refactoring"));
    }


    @Test
    void testWriteReport_Movies() throws Exception {

        Path temp = Path.of("target/test-output/filewriter/test_report_movies.txt");
        Files.createDirectories(temp.getParent());

        List<Movie> movies = List.of(
                new Movie("M001", "Inception", "Nolan", "Sci-Fi", 148, 4.8),
                new Movie("M002", "Interstellar", "Nolan", "Sci-Fi", 169, 4.6)
        );

        FileWriter.writeReport(temp, "user-movie", movies);

        List<String> lines = Files.readAllLines(temp);

        assertFalse(lines.isEmpty());
        assertEquals("Recommendations for user user-movie", lines.get(0));
        assertTrue(lines.get(1).contains("Inception"));
        assertTrue(lines.get(2).contains("Interstellar"));
    }


    @Test
    void testWriteReport_Courses() throws Exception {

        Path temp = Path.of("target/test-output/filewriter/test_report_courses.txt");
        Files.createDirectories(temp.getParent());

        List<Course> courses = List.of(
                new Course("C001", "Machine Learning", 4.8, "Andrew Ng", "Intermediate", "AI"),
                new Course("C002", "Databases", 4.5, "Jennifer Widom", "Intermediate", "Computer Science")
        );

        FileWriter.writeReport(temp, "user-course", courses);

        List<String> lines = Files.readAllLines(temp);

        assertFalse(lines.isEmpty());
        assertEquals("Recommendations for user user-course", lines.get(0));
        assertTrue(lines.get(1).contains("Machine Learning"));
        assertTrue(lines.get(2).contains("Databases"));
    }


    @Test
    void testWriteReport_Users() throws Exception {

        Path temp = Path.of("target/test-output/filewriter/test_report_users.txt");
        Files.createDirectories(temp.getParent());

        List<User> users = List.of(
                new User("U001", "Mohammad", List.of("Programming", "AI"), 4.0),
                new User("U002", "Salma", List.of("Classic", "Drama"), 3.5)
        );

        FileWriter.writeUserReport(temp,"user-user",users);


        List<String> lines = Files.readAllLines(temp);

        assertFalse(lines.isEmpty());
        assertEquals("Recommendations for user user-user", lines.get(0));

        assertTrue(lines.get(1).contains("Mohammad"));
        assertTrue(lines.get(2).contains("Salma"));
    }


    @Test
    void testWriteReport_EmptyItems() throws Exception {

        Path temp = Path.of("target/test-output/filewriter/test_report_empty.txt");
        Files.createDirectories(temp.getParent());

        FileWriter.writeReport(temp, "empty-user", List.of());

        List<String> lines = Files.readAllLines(temp);

        assertEquals(1, lines.size());
        assertEquals("Recommendations for user empty-user", lines.get(0));
    }


    @Test
    void testWriteReport_InvalidPath() {

        Path path = Path.of("/invalid/path/report.txt"); // غير صالح

        List<Book> books = List.of(
                new Book("B007", "1984", 4.8, "George Orwell", "Dystopian")
        );

        assertThrows(Exception.class, () -> {
            FileWriter.writeReport(path, "bad-user", books);
        });
    }
}
