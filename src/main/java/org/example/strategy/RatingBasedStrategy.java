package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

/**
 * A simple scoring strategy that ranks items purely based on their rating.
 * <p>
 * This strategy performs no transformations, weighting, or user-specific
 * adjustments. It simply returns the item's original rating value.
 * <br><br>
 * It is useful when you want:
 * <ul>
 *     <li>Basic ranking without personalization</li>
 *     <li>A fallback scoring approach</li>
 *     <li>Clear and predictable results based solely on item quality</li>
 * </ul>
 *
 * @param <T> the type of {@link Item} being scored
 */
public class RatingBasedStrategy<T extends Item> implements ScoringStrategy<T> {

    /**
     * Returns the item's raw rating as its score.
     *
     * @param item the item being evaluated
     * @param user the user (not used in this strategy)
     * @return the item's rating value
     */
    @Override
    public double score(T item, User user) {
        return item.getRating();
    }
}
