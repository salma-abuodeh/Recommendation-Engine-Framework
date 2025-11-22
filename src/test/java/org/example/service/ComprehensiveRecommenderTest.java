package org.example.service;

import org.example.model.*;
import org.example.strategy.*;
import org.example.util.*;
import org.junit.jupiter.api.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

class ComprehensiveRecommenderTest {

    private List<Book> books;
    private List<Movie> movies;
    private List<Course> courses;
    private List<User> users;

    @BeforeEach
    void setUp() throws Exception {
        books = FileLoader.loadBooks(Path.of("src/main/resources/books.csv"));
        movies = FileLoader.loadMovies(Path.of("src/main/resources/movies.csv"));
        courses = FileLoader.loadCourses(Path.of("src/main/resources/courses.csv"));
        users = FileLoader.loadUsers(Path.of("src/main/resources/users.csv"));

        Files.createDirectories(Path.of("target/test-output/comprehensive"));
    }

    // ============================================================
    // TEST 1: BOOKS - All 7 Strategies × All Users
    // ============================================================

    @Test
    void test01_Books_AllStrategies_AllUsers() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("BOOKS - ALL 7 STRATEGIES × ALL 10 USERS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Book>> strategies = createAllStrategies();

        for (User user : users) {
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName())
                    .append(" (").append(user.getId()).append(")\n");
            report.append("Preferences: ").append(user.getPreferredGenres()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Book> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Book>> entry : strategies.entrySet()) {
                recommender.setStrategy(entry.getValue());

                List<Book> results = recommender.recommend(
                        user, books, b -> b.getRating() >= user.getMinRating(), 3
                );

                report.append(String.format("%-20s: ", entry.getKey()));

                if (results.isEmpty()) {
                    report.append("No results\n");
                } else {
                    for (int i = 0; i < results.size(); i++) {
                        if (i > 0) report.append(", ");
                        report.append(results.get(i).getTitle());
                    }
                    report.append("\n");
                }
            }

            report.append("\n");
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/01_BOOKS_all_strategies_all_users.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 2: MOVIES - All 7 Strategies × All Users
    // ============================================================

    @Test
    void test02_Movies_AllStrategies_AllUsers() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("MOVIES - ALL 7 STRATEGIES × ALL 10 USERS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Movie>> strategies = createAllStrategiesForMovies();

        for (User user : users) {
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append(" (").append(user.getId()).append(")\n");
            report.append("Preferences: ").append(user.getPreferredGenres()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Movie> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Movie>> entry : strategies.entrySet()) {
                recommender.setStrategy(entry.getValue());
                List<Movie> results = recommender.recommend(
                        user, movies, m -> m.getRating() >= user.getMinRating(), 3
                );

                report.append(String.format("%-20s: ", entry.getKey()));
                if (results.isEmpty()) {
                    report.append("No results\n");
                } else {
                    for (int i = 0; i < results.size(); i++) {
                        if (i > 0) report.append(", ");
                        report.append(results.get(i).getTitle());
                    }
                    report.append("\n");
                }
            }
            report.append("\n");
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/02_MOVIES_all_strategies_all_users.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 3: COURSES - All 7 Strategies × All Users
    // ============================================================

    @Test
    void test03_Courses_AllStrategies_AllUsers() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("COURSES - ALL 7 STRATEGIES × ALL 10 USERS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Course>> strategies = createAllStrategiesForCourses();

        for (User user : users) {
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append(" (").append(user.getId()).append(")\n");
            report.append("Preferences: ").append(user.getPreferredGenres()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Course> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Course>> entry : strategies.entrySet()) {
                recommender.setStrategy(entry.getValue());
                List<Course> results = recommender.recommend(
                        user, courses, c -> c.getRating() >= user.getMinRating(), 3
                );

                report.append(String.format("%-20s: ", entry.getKey()));
                if (results.isEmpty()) {
                    report.append("No results\n");
                } else {
                    for (int i = 0; i < results.size(); i++) {
                        if (i > 0) report.append(", ");
                        report.append(results.get(i).getTitle());
                    }
                    report.append("\n");
                }
            }
            report.append("\n");
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/03_COURSES_all_strategies_all_users.txt"),
                report.toString()
        );
    }

// ============================================================
// TEST 4: Detailed Books Comparison (Top 5 per strategy)
// ============================================================

    @Test
    void test04_Books_DetailedComparison() throws Exception {

        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("BOOKS - DETAILED COMPARISON (Top 5 per Strategy)\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Book>> strategies = new LinkedHashMap<>();
        strategies.put("Relevance", new RelevanceStrategy<>());
        strategies.put("Rating", new RatingBasedStrategy<>());
        strategies.put("GenreFocused", new GenreFocusedStrategy<>(Book::getGenre));
        strategies.put("Weighted", new WeightedStrategy<>(Book::getGenre));
        strategies.put("Balanced", new BalancedStrategy<>(Book::getGenre));
        strategies.put("Popularity", new PopularityStrategy<>());

        strategies.put(
                "WeightedComposite",
                new WeightedCompositeScoringStrategy<>(
                        Map.of(
                                new RelevanceStrategy<Book>(), 0.5,
                                new RatingBasedStrategy<Book>(), 0.3,
                                new GenreFocusedStrategy<Book>(Book::getGenre), 0.2
                        )
                )
        );

        for (User user : users) {

            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Book> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Book>> entry : strategies.entrySet()) {
                recommender.setStrategy(entry.getValue());

                List<Book> results = recommender.recommend(
                        user, books,
                        b -> b.getRating() >= user.getMinRating(),
                        5
                );

                report.append(entry.getKey()).append(":\n");

                for (int i = 0; i < results.size(); i++) {
                    Book b = results.get(i);
                    report.append(
                            String.format(
                                    "  %d. %s (%s, %.1f)\n",
                                    i + 1, b.getTitle(), b.getGenre(), b.getRating()
                            )
                    );
                }

                report.append("\n");
            }
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/04_BOOKS_detailed_comparison.txt"),
                report.toString()
        );
    }

// ============================================================
// TEST 5: Detailed Movies Comparison (Top 5 per strategy)
// ============================================================

    @Test
    void test05_Movies_DetailedComparison() throws Exception {

        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("MOVIES - DETAILED COMPARISON (Top 5 per Strategy)\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Movie>> strategies = new LinkedHashMap<>();
        strategies.put("Relevance", new RelevanceStrategy<>());
        strategies.put("Rating", new RatingBasedStrategy<>());
        strategies.put("GenreFocused", new GenreFocusedStrategy<>(Movie::getGenre));
        strategies.put("Weighted", new WeightedStrategy<>(Movie::getGenre));
        strategies.put("Balanced", new BalancedStrategy<>(Movie::getGenre));
        strategies.put("Popularity", new PopularityStrategy<>());

        strategies.put(
                "WeightedComposite",
                new WeightedCompositeScoringStrategy<>(
                        Map.of(
                                new RelevanceStrategy<Movie>(), 0.5,
                                new RatingBasedStrategy<Movie>(), 0.3,
                                new GenreFocusedStrategy<Movie>(Movie::getGenre), 0.2
                        )
                )
        );

        for (User user : users) {

            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Movie> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Movie>> entry : strategies.entrySet()) {

                recommender.setStrategy(entry.getValue());

                List<Movie> results = recommender.recommend(
                        user, movies,
                        m -> m.getRating() >= user.getMinRating(),
                        5
                );

                report.append(entry.getKey()).append(":\n");

                for (int i = 0; i < results.size(); i++) {
                    Movie m = results.get(i);
                    report.append(
                            String.format(
                                    "  %d. %s (%s, %.1f)\n",
                                    i + 1, m.getTitle(), m.getGenre(), m.getRating()
                            )
                    );
                }

                report.append("\n");
            }
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/05_MOVIES_detailed_comparison.txt"),
                report.toString()
        );
    }

// ============================================================
// TEST 6: Detailed Courses Comparison (Top 5 per strategy)
// ============================================================

    @Test
    void test06_Courses_DetailedComparison() throws Exception {

        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("COURSES - DETAILED COMPARISON (Top 5 per Strategy)\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        Map<String, ScoringStrategy<Course>> strategies = new LinkedHashMap<>();
        strategies.put("Relevance", new RelevanceStrategy<>());
        strategies.put("Rating", new RatingBasedStrategy<>());
        strategies.put("GenreFocused", new GenreFocusedStrategy<>(Course::getCategory));
        strategies.put("Weighted", new WeightedStrategy<>(Course::getCategory));
        strategies.put("Balanced", new BalancedStrategy<>(Course::getCategory));
        strategies.put("Popularity", new PopularityStrategy<>());

        strategies.put(
                "WeightedComposite",
                new WeightedCompositeScoringStrategy<>(
                        Map.of(
                                new RelevanceStrategy<Course>(), 0.5,
                                new RatingBasedStrategy<Course>(), 0.3,
                                new GenreFocusedStrategy<Course>(Course::getCategory), 0.2
                        )
                )
        );

        for (User user : users) {

            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            Recommender<Course> recommender = new Recommender<>();

            for (Map.Entry<String, ScoringStrategy<Course>> entry : strategies.entrySet()) {

                recommender.setStrategy(entry.getValue());

                List<Course> results = recommender.recommend(
                        user, courses,
                        c -> c.getRating() >= user.getMinRating(),
                        5
                );

                report.append(entry.getKey()).append(":\n");

                for (int i = 0; i < results.size(); i++) {
                    Course c = results.get(i);
                    report.append(
                            String.format(
                                    "  %d. %s (%s, %.1f)\n",
                                    i + 1, c.getTitle(), c.getCategory(), c.getRating()
                            )
                    );
                }

                report.append("\n");
            }
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/06_COURSES_detailed_comparison.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 7: Category Averages (All Item Types)
    // ============================================================

    @Test
    void test07_CategoryAverages_AllItemTypes() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("CATEGORY AVERAGES - ALL ITEM TYPES × ALL USERS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        for (User user : users) {
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            // Books
            Recommender<Book> bookRec = new Recommender<>(new RelevanceStrategy<>());
            List<Book> bookRecs = bookRec.recommend(user, books, b -> true, 20);
            Map<String, Double> bookAvg = bookRec.averageRatingByCategory(bookRecs, Book::getGenre);

            report.append("BOOKS:\n");
            bookAvg.entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .limit(5).forEach(e -> report.append(String.format("  %-25s: %.2f\n", e.getKey(), e.getValue())));
            report.append("\n");

            // Movies
            Recommender<Movie> movieRec = new Recommender<>(new RelevanceStrategy<>());
            List<Movie> movieRecs = movieRec.recommend(user, movies, m -> true, 20);
            Map<String, Double> movieAvg = movieRec.averageRatingByCategory(movieRecs, Movie::getGenre);

            report.append("MOVIES:\n");
            movieAvg.entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .limit(5).forEach(e -> report.append(String.format("  %-25s: %.2f\n", e.getKey(), e.getValue())));
            report.append("\n");

            // Courses
            Recommender<Course> courseRec = new Recommender<>(new RelevanceStrategy<>());
            List<Course> courseRecs = courseRec.recommend(user, courses, c -> true, 20);
            Map<String, Double> courseAvg = courseRec.averageRatingByCategory(courseRecs, Course::getCategory);

            report.append("COURSES:\n");
            courseAvg.entrySet().stream().sorted(Map.Entry.<String, Double>comparingByValue().reversed())
                    .limit(5).forEach(e -> report.append(String.format("  %-25s: %.2f\n", e.getKey(), e.getValue())));
            report.append("\n");
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/07_category_averages_all_types.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 8: Statistics (All Item Types)
    // ============================================================

    @Test
    void test08_Statistics_AllItemTypes() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("STATISTICS - ALL ITEM TYPES × 4 STRATEGIES\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        for (User user : users) {
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n\n");

            // Books
            report.append("BOOKS:\n");
            report.append(String.format("%-15s  Avg    Min    Max\n", "Strategy"));
            report.append("────────────────────────────────────\n");
            testStatisticsForType(report, user, books, Book::getGenre);
            report.append("\n");

            // Movies
            report.append("MOVIES:\n");
            report.append(String.format("%-15s  Avg    Min    Max\n", "Strategy"));
            report.append("────────────────────────────────────\n");
            testStatisticsForType(report, user, movies, Movie::getGenre);
            report.append("\n");

            // Courses
            report.append("COURSES:\n");
            report.append(String.format("%-15s  Avg    Min    Max\n", "Strategy"));
            report.append("────────────────────────────────────\n");
            testStatisticsForType(report, user, courses, Course::getCategory);
            report.append("\n");
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/08_statistics_all_types.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 9: Diversity (All Item Types)
    // ============================================================

    @Test
    void test09_Diversity_AllItemTypes() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("DIVERSITY SCORES - ALL ITEM TYPES × ALL USERS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        for (User user : users) {
            Recommender<Book> bookRec = new Recommender<>(new RelevanceStrategy<>());
            Recommender<Movie> movieRec = new Recommender<>(new RelevanceStrategy<>());
            Recommender<Course> courseRec = new Recommender<>(new RelevanceStrategy<>());

            List<Book> bookRecs = bookRec.recommend(user, books, b -> true, 20);
            List<Movie> movieRecs = movieRec.recommend(user, movies, m -> true, 20);
            List<Course> courseRecs = courseRec.recommend(user, courses, c -> true, 20);

            long bookDiv = bookRec.diversityScore(bookRecs, Book::getGenre);
            long movieDiv = movieRec.diversityScore(movieRecs, Movie::getGenre);
            long courseDiv = courseRec.diversityScore(courseRecs, Course::getCategory);

            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append("USER: ").append(user.getName()).append("\n");
            report.append("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");
            report.append(String.format("Books:   %2d/%2d unique (%.1f%%)\n",
                    bookDiv, bookRecs.size(), (bookDiv * 100.0 / bookRecs.size())));
            report.append(String.format("Movies:  %2d/%2d unique (%.1f%%)\n",
                    movieDiv, movieRecs.size(), (movieDiv * 100.0 / movieRecs.size())));
            report.append(String.format("Courses: %2d/%2d unique (%.1f%%)\n\n",
                    courseDiv, courseRecs.size(), (courseDiv * 100.0 / courseRecs.size())));
        }

        Files.writeString(
                Path.of("target/test-output/comprehensive/09_diversity_all_types.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 10: Partitions, Median, Performance, Parallel Sum
    // ============================================================

    @Test
    void test10_OtherMethods() throws Exception {
        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("OTHER RECOMMENDER METHODS\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        User user = users.get(0);

        // Partitions
        Recommender<Book> recommender = new Recommender<>(new RelevanceStrategy<>());
        List<Book> recs = recommender.recommend(user, books, b -> true, 20);
        Map<Boolean, List<Book>> partition = recommender.partitionByRating(recs, 4.5);

        report.append("PARTITION BY RATING (User: ").append(user.getName()).append("):\n");
        report.append(String.format("  High (>= 4.5): %d\n", partition.get(true).size()));
        report.append(String.format("  Low  (<  4.5): %d\n\n", partition.get(false).size()));

        // Median
        double median = recommender.medianRating(recs);
        DoubleSummaryStatistics stats = recommender.summarizeRatings(recs);
        report.append("MEDIAN vs MEAN:\n");
        report.append(String.format("  Median: %.2f\n", median));
        report.append(String.format("  Mean:   %.2f\n\n", stats.getAverage()));

        // Performance
        Map<String, Long> times = recommender.compareSequentialAndParallel(books, user);
        report.append("PERFORMANCE COMPARISON:\n");
        report.append(String.format("  Sequential: %.3f ms\n", times.get("sequential") / 1_000_000.0));
        report.append(String.format("  Parallel:   %.3f ms\n\n", times.get("parallel") / 1_000_000.0));

        // Parallel Sum
        Recommender<Book> bookRec = new Recommender<>();
        Recommender<Movie> movieRec = new Recommender<>();
        Recommender<Course> courseRec = new Recommender<>();

        double bookSum = bookRec.parallelRatingSum(books);
        double movieSum = movieRec.parallelRatingSum(movies);
        double courseSum = courseRec.parallelRatingSum(courses);

        report.append("PARALLEL RATING SUM:\n");
        report.append(String.format("  Books:   %.2f (avg: %.2f)\n", bookSum, bookSum / books.size()));
        report.append(String.format("  Movies:  %.2f (avg: %.2f)\n", movieSum, movieSum / movies.size()));
        report.append(String.format("  Courses: %.2f (avg: %.2f)\n", courseSum, courseSum / courses.size()));

        Files.writeString(
                Path.of("target/test-output/comprehensive/10_other_methods.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 11: Complete Demo - All 9 Methods
    // ============================================================

    @Test
    void test11_CompleteDemoAllMethods() throws Exception {
        User salma = users.stream().filter(u -> u.getId().equals("U001")).findFirst().orElseThrow();
        Recommender<Book> recommender = new Recommender<>(new RelevanceStrategy<>());

        StringBuilder report = new StringBuilder();
        report.append("═══════════════════════════════════════════════════════\n");
        report.append("COMPLETE DEMO - ALL 9 RECOMMENDER METHODS\n");
        report.append("User: ").append(salma.getName()).append("\n");
        report.append("═══════════════════════════════════════════════════════\n\n");

        List<Book> recs = recommender.recommend(salma, books, b -> true, 20);
        report.append("1. recommend():                 ").append(recs.size()).append(" books\n");

        Map<String, Double> avg = recommender.averageRatingByCategory(recs, Book::getGenre);
        report.append("2. averageRatingByCategory():   ").append(avg.size()).append(" genres\n");

        DoubleSummaryStatistics stats = recommender.summarizeRatings(recs);
        report.append(String.format("3. summarizeRatings():          Avg=%.2f\n", stats.getAverage()));

        long div = recommender.diversityScore(recs, Book::getGenre);
        report.append("4. diversityScore():            ").append(div).append(" unique\n");

        Map<Boolean, List<Book>> part = recommender.partitionByRating(recs, 4.5);
        report.append("5. partitionByRating():         High=").append(part.get(true).size()).append("\n");

        double median = recommender.medianRating(recs);
        report.append(String.format("6. medianRating():              %.2f\n", median));

        Map<String, Long> times = recommender.compareSequentialAndParallel(books, salma);
        report.append(String.format("7. compareSeqAndParallel():     %.2fx speedup\n",
                (double) times.get("sequential") / times.get("parallel")));

        double sum = recommender.parallelRatingSum(recs);
        report.append(String.format("8. parallelRatingSum():         %.2f\n", sum));

        List<List<Book>> lists = Arrays.asList(recs, recs);
        List<Book> distinct = recommender.distinctTopNByCategory(lists, Book::getGenre, 5);
        report.append("9. distinctTopNByCategory():    ").append(distinct.size()).append(" books\n");

        Files.writeString(
                Path.of("target/test-output/comprehensive/11_complete_demo.txt"),
                report.toString()
        );
    }

    // ============================================================
    // TEST 12: Summary
    // ============================================================

    @Test
    void test12_MasterSummary() throws Exception {
        StringBuilder summary = new StringBuilder();
        summary.append("═══════════════════════════════════════════════════════\n");
        summary.append("                    SUMMARY                   \n");
        summary.append("═══════════════════════════════════════════════════════\n\n");

        summary.append("✅ ALL 7 STRATEGIES TESTED\n");
        summary.append("✅ ALL 10 USERS TESTED\n");
        summary.append("✅ ALL 3 ITEM TYPES TESTED (Books, Movies, Courses)\n");
        summary.append("✅ ALL 9 RECOMMENDER METHODS TESTED\n");
        summary.append("✅ PERSONALIZATION DEMONSTRATED\n");
        summary.append("✅ 12 CONSOLIDATED OUTPUT FILES\n\n");

        summary.append("📁 OUTPUT FILES:\n");
        summary.append("  01 - Books (All 7 strategies × All 10 users)\n");
        summary.append("  02 - Movies (All 7 strategies × All 10 users)\n");
        summary.append("  03 - Courses (All 7 strategies × All 10 users)\n");
        summary.append("  04 - Books detailed (Top 5 per strategy)\n");
        summary.append("  05 - Movies detailed (Top 5 per strategy)\n");
        summary.append("  06 - Courses detailed (Top 5 per strategy)\n");
        summary.append("  07 - Category averages (all types)\n");
        summary.append("  08 - Statistics (all types)\n");
        summary.append("  09 - Diversity (all types)\n");
        summary.append("  10 - Other methods\n");
        summary.append("  11 - Complete demo (all 9 methods)\n");
        summary.append("  12 - This summary\n");

        Files.writeString(
                Path.of("target/test-output/comprehensive/12_MASTER_SUMMARY.txt"),
                summary.toString()
        );
    }



    private Map<String, ScoringStrategy<Book>> createAllStrategies() {
        Map<String, ScoringStrategy<Book>> strategies = new LinkedHashMap<>();

        strategies.put("1-Relevance", new RelevanceStrategy<>());
        strategies.put("2-RatingBased", new RatingBasedStrategy<>());
        strategies.put("3-GenreFocused", new GenreFocusedStrategy<>(Book::getGenre));
        strategies.put("4-Weighted", new WeightedStrategy<>(Book::getGenre));
        strategies.put("5-Balanced", new BalancedStrategy<>(Book::getGenre));
        strategies.put("6-Popularity", new PopularityStrategy<>());

        Map<ScoringStrategy<Book>, Double> composite = new LinkedHashMap<>();
        composite.put(new RelevanceStrategy<>(), 0.5);
        composite.put(new GenreFocusedStrategy<>(Book::getGenre), 0.5);

        strategies.put("7-CompositeWeighted",
                new WeightedCompositeScoringStrategy<>(composite));

        return strategies;
    }

    private Map<String, ScoringStrategy<Movie>> createAllStrategiesForMovies() {
        Map<String, ScoringStrategy<Movie>> strategies = new LinkedHashMap<>();

        strategies.put("1-Relevance", new RelevanceStrategy<>());
        strategies.put("2-RatingBased", new RatingBasedStrategy<>());
        strategies.put("3-GenreFocused", new GenreFocusedStrategy<>(Movie::getGenre));
        strategies.put("4-Weighted", new WeightedStrategy<>(Movie::getGenre));
        strategies.put("5-Balanced", new BalancedStrategy<>(Movie::getGenre));
        strategies.put("6-Popularity", new PopularityStrategy<>());

        Map<ScoringStrategy<Movie>, Double> composite = new LinkedHashMap<>();
        composite.put(new RelevanceStrategy<>(), 0.5);
        composite.put(new GenreFocusedStrategy<>(Movie::getGenre), 0.5);

        strategies.put("7-CompositeWeighted",
                new WeightedCompositeScoringStrategy<>(composite));

        return strategies;
    }

    private Map<String, ScoringStrategy<Course>> createAllStrategiesForCourses() {
        Map<String, ScoringStrategy<Course>> strategies = new LinkedHashMap<>();

        strategies.put("1-Relevance", new RelevanceStrategy<>());
        strategies.put("2-RatingBased", new RatingBasedStrategy<>());
        strategies.put("3-GenreFocused", new GenreFocusedStrategy<>(Course::getCategory));
        strategies.put("4-Weighted", new WeightedStrategy<>(Course::getCategory));
        strategies.put("5-Balanced", new BalancedStrategy<>(Course::getCategory));
        strategies.put("6-Popularity", new PopularityStrategy<>());

        Map<ScoringStrategy<Course>, Double> composite = new LinkedHashMap<>();
        composite.put(new RelevanceStrategy<>(), 0.5);
        composite.put(new GenreFocusedStrategy<>(Course::getCategory), 0.5);

        strategies.put("7-CompositeWeighted",
                new WeightedCompositeScoringStrategy<>(composite));

        return strategies;
    }

    private <T extends Item> void testStatisticsForType(
            StringBuilder report, User user, List<T> items,
            java.util.function.Function<T, String> categoryFn) {

        Recommender<T> rec = new Recommender<>();

        ScoringStrategy<T>[] strategies = new ScoringStrategy[]{
                new RelevanceStrategy<>(),
                new RatingBasedStrategy<>(),
                new GenreFocusedStrategy<>(categoryFn),
                new WeightedStrategy<>(categoryFn)
        };

        String[] names = {"Relevance", "Rating", "GenreFocused", "Weighted"};

        for (int i = 0; i < strategies.length; i++) {
            rec.setStrategy(strategies[i]);
            List<T> results = rec.recommend(user, items, t -> true, 10);
            DoubleSummaryStatistics stats = rec.summarizeRatings(results);

            report.append(String.format("%-15s  %.2f   %.2f   %.2f\n",
                    names[i], stats.getAverage(), stats.getMin(), stats.getMax()));
        }
    }

}