package org.example.util;

import org.example.model.*;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.*;

public class ParallelLoader {

    private final ExecutorService executor =
            Executors.newFixedThreadPool(4); // 4 threads

    public record LoadedData(
            List<Book> books,
            List<Movie> movies,
            List<Course> courses,
            List<User> users
    ) {}

    public LoadedData loadAll(Path dataFolder) throws Exception {

        Future<List<Book>> booksFuture = executor.submit(() ->
                FileLoader.loadBooks(dataFolder.resolve("books.csv"))
        );

        Future<List<Movie>> moviesFuture = executor.submit(() ->
                FileLoader.loadMovies(dataFolder.resolve("movies.csv"))
        );

        Future<List<Course>> coursesFuture = executor.submit(() ->
                FileLoader.loadCourses(dataFolder.resolve("courses.csv"))
        );

        Future<List<User>> usersFuture = executor.submit(() ->
                FileLoader.loadUsers(dataFolder.resolve("users.csv"))
        );

        // رجّع البيانات بعد ما تخلص
        return new LoadedData(
                booksFuture.get(),
                moviesFuture.get(),
                coursesFuture.get(),
                usersFuture.get()
        );
    }

    public void shutdown() {
        executor.shutdown();
    }
}
