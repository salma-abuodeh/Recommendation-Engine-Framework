package org.example.util;

import org.example.model.*;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.*;

/**
 * A utility class for parallel loading of data files.
 * <p>
 * This class uses an {@link ExecutorService} with a fixed thread pool
 * to load Books, Movies, Courses, and Users concurrently from CSV files.
 * </p>
 * <p>
 * It enhances performance by processing I/O operations in parallel,
 * reducing the total loading time when working with large datasets.
 * </p>
 */
public class ParallelLoader {

    /**
     * Executor service responsible for running file loading tasks in parallel.
     * Configured to use a fixed pool of 4 threads.
     */
    private final ExecutorService executor =
            Executors.newFixedThreadPool(4); // 4 threads

    /**
     * A record that stores the aggregated results of all loaded data types.
     * <p>
     * Contains lists of:
     * <ul>
     *     <li>{@link Book}</li>
     *     <li>{@link Movie}</li>
     *     <li>{@link Course}</li>
     *     <li>{@link User}</li>
     * </ul>
     * </p>
     */
    public record LoadedData(
            List<Book> books,
            List<Movie> movies,
            List<Course> courses,
            List<User> users
    ) {}

    /**
     * Loads all datasets (books, movies, courses, users) from the specified folder
     * in parallel using asynchronous tasks.
     * <p>
     * Each file is read by a separate thread submitted to the executor service.
     * The method blocks until all futures complete and then returns the combined results.
     * </p>
     *
     * @param dataFolder the directory containing the CSV files
     * @return a {@link LoadedData} instance containing all loaded lists
     * @throws Exception if any file loading task fails
     */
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

    /**
     * Shuts down the executor service.
     * <p>
     * Should be called after all loading operations are finished
     * to release thread resources.
     * </p>
     */
    public void shutdown() {
        executor.shutdown();
    }
}
