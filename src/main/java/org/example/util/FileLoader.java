package org.example.util;

import org.example.model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * A utility class for loading domain model objects (Book, Movie, Course, User)
 * from CSV files. Each method reads the given file, skips the header line,
 * parses the CSV columns, and maps the data into corresponding model objects.
 *
 * <p>This class is final and cannot be instantiated.</p>
 */
public final class FileLoader {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private FileLoader() {}

    /**
     * Loads a list of {@link Book} objects from a CSV file.
     * <p>
     * Expected CSV format (5+ columns):
     * id, title, rating, author, genre
     * </p>
     *
     * @param path the path to the CSV file
     * @return a list of Book objects parsed from the file
     * @throws IOException if an I/O error occurs while reading the file
     */
    public static List<Book> loadBooks(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines.skip(1)
                    .map(l -> l.split(","))
                    .filter(a -> a.length >= 5)
                    .map(a -> new Book(
                            a[0].trim(),
                            a[1].trim(),
                            Double.parseDouble(a[2].trim()),
                            a[3].trim(),
                            a[4].trim()
                    ))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Loads a list of {@link Movie} objects from a CSV file.
     * <p>
     * Expected CSV format (6+ columns):
     * id, title, rating, director, duration, genre
     * </p>
     *
     * @param path the path to the CSV file
     * @return a list of Movie objects parsed from the file
     * @throws IOException if an I/O error occurs while reading the file
     */
    public static List<Movie> loadMovies(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines.skip(1)
                    .map(l -> l.split(","))  // CSV fields
                    .filter(a -> a.length >= 6)
                    .map(a -> new Movie(
                            a[0].trim(),                       // id
                            a[1].trim(),                       // title
                            a[3].trim(),                       // director
                            a[5].trim(),                       // genre
                            Integer.parseInt(a[4].trim()),     // duration
                            Double.parseDouble(a[2].trim())    // rating
                    ))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Loads a list of {@link Course} objects from a CSV file.
     * <p>
     * Expected CSV format (6+ columns):
     * id, name, rating, instructor, category, difficulty
     * </p>
     *
     * @param path the path to the CSV file
     * @return a list of Course objects parsed from the file
     * @throws IOException if an I/O error occurs while reading the file
     */
    public static List<Course> loadCourses(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines.skip(1)
                    .map(l -> l.split(","))
                    .filter(a -> a.length >= 6)
                    .map(a -> new Course(
                            a[0].trim(),
                            a[1].trim(),
                            Double.parseDouble(a[2].trim()),
                            a[3].trim(),
                            a[4].trim(),
                            a[5].trim()
                    ))
                    .collect(Collectors.toList());
        }
    }

    /**
     * Loads a list of {@link User} objects from a CSV file.
     * <p>
     * Expected CSV format (4+ columns):
     * id, name, minRating, genres (pipe-separated)
     * </p>
     *
     * <p>Genres column may contain multiple values separated by "|".</p>
     *
     * @param path the path to the CSV file
     * @return a list of User objects parsed from the file
     * @throws IOException if an I/O error occurs while reading the file
     */
    public static List<User> loadUsers(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {

            return lines.skip(1)
                    .map(l -> l.split(","))  // CSV fields
                    .filter(a -> a.length >= 4)
                    .map(a -> {
                        String id = a[0].trim();
                        String name = a[1].trim();

                        double minRating = Double.parseDouble(a[2].trim());

                        List<String> genres = Arrays.stream(
                                        a[3].replace("\"", "").split("\\|")
                                )
                                .map(String::trim)
                                .toList();

                        return new User(id, name, genres, minRating);
                    })
                    .collect(Collectors.toList());
        }
    }

}
