package org.example.service;

import org.example.model.Item;
import org.example.model.User;
import org.example.strategy.RatingBasedStrategy;
import org.example.strategy.ScoringStrategy;

import java.util.*;
import java.util.concurrent.ForkJoinPool;
import java.util.function.*;
import java.util.stream.*;

public class Recommender<T extends Item> {

    private ScoringStrategy<T> strategy;

    public Recommender() {
        this.strategy = new RatingBasedStrategy<>();
    }

    public Recommender(ScoringStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ScoringStrategy<T> strategy) {
        this.strategy = strategy;
    }

    public List<T> recommend(User user, List<T> items, Predicate<T> filter, int limit) {
        return recommend(user, items, this.strategy, filter, limit);
    }

    public List<T> recommend(User user, List<T> items,
                             ScoringStrategy<T> strategy,
                             Predicate<T> filter, int limit) {
        return items.stream()
                .filter(filter)
                .sorted(Comparator.comparingDouble((T i) -> strategy.score(i, user)).reversed())
                .limit(limit)
                .collect(Collectors.toList());
    }

    public Map<String, Double> averageRatingByCategory(List<T> items, Function<T, String> categoryFn) {
        return items.stream()
                .collect(Collectors.groupingBy(categoryFn, Collectors.averagingDouble(Item::getRating)));
    }

    public DoubleSummaryStatistics summarizeRatings(List<T> items) {
        return items.stream()
                .collect(Collectors.summarizingDouble(Item::getRating));
    }

    public long diversityScore(List<T> items, Function<T, String> categoryFn) {
        return items.stream()
                .map(categoryFn)
                .distinct()
                .count();
    }

    public Map<Boolean, List<T>> partitionByRating(List<T> items, double threshold) {
        return items.stream()
                .collect(Collectors.partitioningBy(i -> i.getRating() >= threshold));
    }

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
                                (a, b) -> a
                        ),
                        m -> m.values().stream()
                                .sorted(Comparator.comparingDouble((T i) -> i.getRating()).reversed())
                                .limit(n)
                                .collect(Collectors.toList())
                ));
    }

    public double medianRating(List<T> items) {
        List<Double> sortedRatings = items.stream()
                .map(Item::getRating)
                .sorted()
                .collect(Collectors.toList());

        int size = sortedRatings.size();
        if (size == 0) return 0.0;
        if (size % 2 == 1) {
            return sortedRatings.get(size / 2);
        } else {
            double mid1 = sortedRatings.get(size / 2 - 1);
            double mid2 = sortedRatings.get(size / 2);
            return (mid1 + mid2) / 2.0;
        }
    }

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

    public double parallelRatingSum(List<T> items) {
        ForkJoinPool pool = new ForkJoinPool();
        RatingSumTask<T> task = new RatingSumTask<>(items, 0, items.size());
        double result = pool.invoke(task);
        pool.shutdown();
        return result;
    }
}