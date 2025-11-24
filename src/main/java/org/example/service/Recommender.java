package org.example.service;

import org.example.model.Item;
import org.example.model.User;
import org.example.strategy.RatingBasedStrategy;
import org.example.strategy.ScoringStrategy;

import java.util.*;
import java.util.concurrent.ForkJoinPool;
import java.util.function.*;
import java.util.stream.*;

/**
 * A generic recommendation engine that supports multiple scoring strategies and
 * provides analytics utilities such as category averages, diversity, median rating,
 * partitions, and performance comparisons.
 * <p>
 * This class is designed to work with any item type {@code T} that extends {@link Item}.
 * The recommendation behavior is customizable through the Strategy Pattern
 * using implementations of {@link ScoringStrategy}.
 *
 * @param <T> item type extending {@link Item}
 */
public class Recommender<T extends Item> {

    /** The current scoring strategy used to rank items. */
    private ScoringStrategy<T> strategy;

    /**
     * Creates a recommender using the default {@link RatingBasedStrategy}.
     */
    public Recommender() {
        this.strategy = new RatingBasedStrategy<>();
    }

    /**
     * Creates a recommender with a custom scoring strategy.
     *
     * @param strategy scoring strategy to use
     */
    public Recommender(ScoringStrategy<T> strategy) {
        this.strategy = strategy;
    }

    /**
     * Updates the scoring strategy at runtime.
     *
     * @param strategy new strategy to apply
     */
    public void setStrategy(ScoringStrategy<T> strategy) {
        this.strategy = strategy;
    }

    /**
     * Recommends the top-N items to a user using the currently selected strategy.
     *
     * @param user   the target user
     * @param items  list of available items
     * @param filter predicate used to filter items
     * @param limit  maximum number of items to return
     * @return ranked list of recommended items
     */
    public List<T> recommend(User user, List<T> items, Predicate<T> filter, int limit) {
        return recommend(user, items, this.strategy, filter, limit);
    }

    /**
     * Recommends the top-N items to a user using a custom scoring strategy.
     *
     * @param user     the target user
     * @param items    list of available items
     * @param strategy scoring strategy to apply
     * @param filter   predicate used to filter items
     * @param limit    maximum number of items to return
     * @return ranked list of recommended items
     */
    public List<T> recommend(User user, List<T> items,
                             ScoringStrategy<T> strategy,
                             Predicate<T> filter, int limit) {

        return items.stream()
                .filter(filter)
                .sorted(
                        Comparator.comparingDouble((T i) -> strategy.score(i, user))
                                .reversed()
                )
                .limit(limit)
                .collect(Collectors.toList());
    }

    /**
     * Computes the average rating of items grouped by a category.
     *
     * @param items      list of items
     * @param categoryFn function mapping an item to its category
     * @return map of category → average rating
     */
    public Map<String, Double> averageRatingByCategory(List<T> items, Function<T, String> categoryFn) {
        return items.stream()
                .collect(Collectors.groupingBy(categoryFn, Collectors.averagingDouble(Item::getRating)));
    }

    /**
     * Generates summary statistics (min, max, avg, count) for item ratings.
     *
     * @param items list of items
     * @return rating statistics
     */
    public DoubleSummaryStatistics summarizeRatings(List<T> items) {
        return items.stream()
                .collect(Collectors.summarizingDouble(Item::getRating));
    }

    /**
     * Computes a "diversity score" representing the number of unique categories.
     *
     * @param items      list of items
     * @param categoryFn function mapping items to categories
     * @return count of unique categories
     */
    public long diversityScore(List<T> items, Function<T, String> categoryFn) {
        return items.stream()
                .map(categoryFn)
                .distinct()
                .count();
    }

    /**
     * Splits items into two groups based on a rating threshold.
     *
     * @param items     list of items
     * @param threshold minimum rating for the "true" partition
     * @return map with keys {@code true} and {@code false}
     */
    public Map<Boolean, List<T>> partitionByRating(List<T> items, double threshold) {
        return items.stream()
                .collect(Collectors.partitioningBy(i -> i.getRating() >= threshold));
    }

    /**
     * Combines multiple item lists and selects a distinct set of the top-N items
     * based on category uniqueness, keeping the highest-rated item per category.
     *
     * @param lists      multiple recommendation lists
     * @param categoryFn function mapping items to categories
     * @param n          maximum number of items to return
     * @return list of distinct top items
     */
    public List<T> distinctTopNByCategory(
            List<List<T>> lists,
            Function<T, String> categoryFn,
            int n) {

        return lists.stream()
                .flatMap(List::stream)
                .collect(Collectors.collectingAndThen(
                        Collectors.toMap(
                                categoryFn,
                                i -> i,
                                (a, b) -> a                     // keep first occurrence
                        ),
                        m -> m.values().stream()
                                .sorted(Comparator.comparingDouble((T i) -> i.getRating()).reversed())
                                .limit(n)
                                .collect(Collectors.toList())
                ));
    }

    /**
     * Computes the median rating for a list of items.
     *
     * @param items list of items
     * @return median rating, or 0 if the list is empty
     */
    public double medianRating(List<T> items) {
        List<Double> sortedRatings = items.stream()
                .map(Item::getRating)
                .sorted()
                .collect(Collectors.toList());

        int size = sortedRatings.size();
        if (size == 0) return 0.0;
        if (size % 2 == 1) return sortedRatings.get(size / 2);

        double mid1 = sortedRatings.get(size / 2 - 1);
        double mid2 = sortedRatings.get(size / 2);
        return (mid1 + mid2) / 2.0;
    }

    /**
     * Compares the execution time of sequential and parallel scoring streams.
     *
     * @param items list of items
     * @param user  target user for scoring
     * @return map containing two keys: {@code "sequential"} and {@code "parallel"}
     */
    public Map<String, Long> compareSequentialAndParallel(List<T> items, User user) {
        long startSeq = System.nanoTime();
        items.stream()
                .mapToDouble(i -> strategy.score(i, user))
                .average()
                .orElse(0.0);
        long timeSeq = System.nanoTime() - startSeq;

        long startPar = System.nanoTime();
        items.parallelStream()
                .mapToDouble(i -> strategy.score(i, user))
                .average()
                .orElse(0.0);
        long timePar = System.nanoTime() - startPar;

        Map<String, Long> times = new HashMap<>();
        times.put("sequential", timeSeq);
        times.put("parallel", timePar);
        return times;
    }

    /**
     * Computes the sum of all item ratings using a parallel Fork/Join task.
     *
     * @param items list of items
     * @return total sum of ratings
     */
    public double parallelRatingSum(List<T> items) {
        ForkJoinPool pool = new ForkJoinPool();
        RatingSumTask<T> task = new RatingSumTask<>(items, 0, items.size());
        double result = pool.invoke(task);
        pool.shutdown();
        return result;
    }
}
