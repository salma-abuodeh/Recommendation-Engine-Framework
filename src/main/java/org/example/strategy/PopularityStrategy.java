package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

/**
 * A scoring strategy that boosts item ratings based on a popularity exponent.
 * <p>
 * This strategy assumes that higher-rated items are more "popular" and applies
 * an exponential transformation to emphasize differences between highly rated items.
 * It is useful when you want recommendations to favor widely liked or trending items.
 *
 * <h3>Scoring formula:</h3>
 * <pre>
 * score = (item.getRating()) ^ exponent
 * </pre>
 *
 * <p>
 * A higher exponent increases the impact of popularity, making top-rated items
 * stand out even more in the ranking.
 *
 * <h3>Examples:</h3>
 * <ul>
 *     <li>If rating = 4.0 and exponent = 2 → score = 16.0</li>
 *     <li>If rating = 4.5 and exponent = 1.5 → score ≈ 9.54</li>
 * </ul>
 *
 * @param <T> the type of {@link Item} being scored
 */
public class PopularityStrategy<T extends Item> implements ScoringStrategy<T> {

    private final double exponent;

    /**
     * Creates a PopularityStrategy with a custom exponent.
     *
     * @param exponent the exponent used to amplify item popularity
     */
    public PopularityStrategy(double exponent) {
        this.exponent = exponent;
    }

    /**
     * Creates a PopularityStrategy with a default exponent of 1.5.
     */
    public PopularityStrategy() {
        this(1.5);
    }

    /**
     * Computes the popularity score of an item using exponential scaling.
     *
     * @param item the item to be scored
     * @param user the user for whom the recommendation is generated (not used in this strategy)
     * @return the calculated popularity score
     */
    @Override
    public double score(T item, User user) {
        return Math.pow(item.getRating(), exponent);
    }
}
