package org.example.util;

import org.example.model.Item;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * A generic repository for managing collections of {@link Item} objects.
 * Provides methods for adding, searching, filtering, and sorting elements.
 * <p>
 * This repository is backed by an internal {@link ArrayList} and supports
 * flexible filtering using {@link Predicate}, rating-based queries,
 * keyword search, and multiple sort operations.
 *
 * @param <T> a type that extends {@link Item}
 */
public class Repository<T extends Item> {

    /** Internal list storing all items in the repository. */
    private final List<T> items = new ArrayList<>();

    /**
     * Adds a single item to the repository.
     *
     * @param item the item to add
     */
    public void add(T item) {
        items.add(item);
    }

    /**
     * Adds a collection of items to the repository.
     *
     * @param newItems the items to add
     */
    public void addAll(Collection<? extends T> newItems) {
        items.addAll(newItems);
    }

    /**
     * Searches for an item with the specified ID.
     *
     * @param id the ID to search for
     * @return an {@link Optional} containing the matching item, or empty if not found
     */
    public Optional<T> findById(String id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }

    /**
     * Returns a copy of all items stored in the repository.
     *
     * @return a new list containing all items
     */
    public List<T> findAll() {
        return new ArrayList<>(items);
    }

    /**
     * Filters items based on a provided predicate.
     *
     * @param predicate the condition to apply
     * @return a list of items that satisfy the predicate
     */
    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    /**
     * Returns all items whose titles contain a specified keyword (case-insensitive).
     *
     * @param keyword the text to search for in titles
     * @return a list of matching items
     */
    public List<T> filterByTitleContains(String keyword) {
        return items.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Returns all items with a rating greater than or equal to the specified minimum.
     *
     * @param rating the minimum acceptable rating
     * @return a list of items meeting the rating threshold
     */
    public List<T> filterByMinRating(double rating) {
        return items.stream()
                .filter(i -> i.getRating() >= rating)
                .collect(Collectors.toList());
    }

    /**
     * Returns all items whose ratings fall within a specified inclusive range.
     *
     * @param min the minimum rating (inclusive)
     * @param max the maximum rating (inclusive)
     * @return a list of items within the rating range
     */
    public List<T> filterByRatingRange(double min, double max) {
        return items.stream()
                .filter(i -> i.getRating() >= min && i.getRating() <= max)
                .collect(Collectors.toList());
    }

    /**
     * Returns all items sorted by rating in descending order.
     *
     * @return a list sorted from highest to lowest rating
     */
    public List<T> sortByRatingDesc() {
        return items.stream()
                .sorted(Comparator.comparingDouble(Item::getRating).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Returns all items sorted by title in ascending alphabetical order.
     *
     * @return a list sorted alphabetically by title
     */
    public List<T> sortByTitleAsc() {
        return items.stream()
                .sorted(Comparator.comparing(Item::getTitle))
                .collect(Collectors.toList());
    }

    /**
     * Returns the top N items based on rating (highest first).
     *
     * @param n the number of top-rated items to return
     * @return a list containing the top N items
     */
    public List<T> topN(int n) {
        return items.stream()
                .sorted(Comparator.comparingDouble(Item::getRating).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    /**
     * Applies multiple predicates and returns items that satisfy all of them.
     * <p>
     * Predicates are combined using logical AND.
     *
     * @param predicates a var-arg list of predicates to apply
     * @return a list of items satisfying all conditions
     */
    @SafeVarargs
    public final List<T> filterAll(Predicate<T>... predicates) {
        return items.stream()
                .filter(Arrays.stream(predicates).reduce(x -> true, Predicate::and))
                .collect(Collectors.toList());
    }
}
