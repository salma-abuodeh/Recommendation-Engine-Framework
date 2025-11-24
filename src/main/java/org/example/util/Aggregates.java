package org.example.util;

import org.example.model.Item;

import java.util.List;

/**
 * A utility class that provides aggregate operations for collections
 * of {@link Item} objects. Includes methods for computing average,
 * maximum, and minimum ratings from a list of items.
 * <p>
 * This class is not intended to be instantiated.
 */
public class Aggregates {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private Aggregates() {}

    /**
     * Calculates the average rating of a list of items.
     * <p>
     * If the list is empty, this method returns {@code 0.0}.
     *
     * @param items the list of items to evaluate
     * @return the average rating, or {@code 0.0} if the list contains no items
     */
    public static double averageRating(List<? extends Item> items) {
        return items.stream()
                .mapToDouble(Item::getRating)
                .average()
                .orElse(0.0);
    }

    /**
     * Returns the highest rating among the given items.
     * <p>
     * If the list is empty, this method returns {@code 0.0}.
     *
     * @param items the list of items to evaluate
     * @return the maximum rating, or {@code 0.0} if the list contains no items
     */
    public static double maxRating(List<? extends Item> items) {
        return items.stream()
                .mapToDouble(Item::getRating)
                .max()
                .orElse(0.0);
    }

    /**
     * Returns the lowest rating among the given items.
     * <p>
     * If the list is empty, this method returns {@code 0.0}.
     *
     * @param items the list of items to evaluate
     * @return the minimum rating, or {@code 0.0} if the list contains no items
     */
    public static double minRating(List<? extends Item> items) {
        return items.stream()
                .mapToDouble(Item::getRating)
                .min()
                .orElse(0.0);
    }
}
