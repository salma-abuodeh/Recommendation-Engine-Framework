package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

/**
 * A scoring strategy that prioritizes items matching the user's preferred genres.
 * <p>
 * This strategy increases the score of an item if its genre matches one of the user's
 * preferred genres. Items that do not match receive a fallback score, allowing them to be
 * deprioritized or effectively filtered out depending on configuration.
 *
 * <h3>Scoring behavior:</h3>
 * <ul>
 *     <li><b>Match:</b> score = item.getRating() * boostFactor</li>
 *     <li><b>No match:</b> score = fallbackScore</li>
 *     <li><b>No user or no preferences:</b> score = item.getRating()</li>
 * </ul>
 *
 * <p>
 * This strategy is useful for strongly preference-driven recommendations
 * where genre alignment is the most important factor.
 *
 * @param <T> the type of {@link Item} being scored
 */
public class GenreFocusedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double boostFactor;
    private final double fallbackScore;

    /**
     * Creates a fully configurable GenreFocusedStrategy.
     *
     * @param genreExtractor function that extracts the genre or category from the item
     * @param boostFactor    multiplier applied when the item's genre matches the user's preferences
     * @param fallbackScore  score assigned to non-matching items
     */
    public GenreFocusedStrategy(Function<T, String> genreExtractor,
                                double boostFactor,
                                double fallbackScore) {
        this.genreExtractor = genreExtractor;
        this.boostFactor = boostFactor;
        this.fallbackScore = fallbackScore;
    }

    /**
     * Creates a GenreFocusedStrategy with default parameters:
     * <ul>
     *     <li>boostFactor = 2.0</li>
     *     <li>fallbackScore = 0.0</li>
     * </ul>
     *
     * @param genreExtractor function that extracts genre/category from items
     */
    public GenreFocusedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 2.0, 0.0);
    }

    /**
     * Computes the score for an item based on genre matching and user preferences.
     *
     * @param item the item being scored
     * @param user the user for whom the recommendation is generated
     * @return the calculated score for the item
     */
    @Override
    public double score(T item, User user) {
        if (user == null || user.getPreferredGenres() == null) {
            return item.getRating();
        }

        String genre = genreExtractor.apply(item);

        if (genre != null && user.getPreferredGenres().contains(genre)) {
            return item.getRating() * boostFactor;
        }

        return fallbackScore;
    }
}
