package org.example.util;

import org.example.model.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public final class FileLoader {

    private FileLoader() {}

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

    public static List<Movie> loadMovies(Path path) throws IOException {
        try (Stream<String> lines = Files.lines(path)) {
            return lines.skip(1)
                    .map(l -> l.split(","))  // CSV fields
                    .filter(a -> a.length >= 6)
                    .map(a -> new Movie(
                            a[0].trim(),                       // id (reminder)
                            a[1].trim(),                       // title
                            a[3].trim(),                       // director
                            a[5].trim(),                       // genre
                            Integer.parseInt(a[4].trim()),     // duration
                            Double.parseDouble(a[2].trim())    // rating
                    ))
                    .collect(Collectors.toList());
        }
    }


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
