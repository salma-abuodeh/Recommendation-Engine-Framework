package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

/**
 * A scoring strategy that applies weighted contributions from both
 * the item's rating and the user's preferred genre match.
 *
 * <p>This strategy is useful when recommendations need a balance
 * between pure rating quality and user-specific personalization.
 *
 * <p>The final score is computed using:
 * <ul>
 *     <li><b>Rating Weight</b> – multiplies the item's rating</li>
 *     <li><b>Genre Match Weight</b> – added if the user's preferences include the item’s genre</li>
 *     <li><b>Threshold Penalty</b> – subtracted if the item fails to meet the user's minimum rating</li>
 * </ul>
 *
 * <p>Formula (simplified):
 * <pre>
 * score = (rating × ratingWeight)
 *         + (genreMatch ? genreMatchWeight : 0)
 *         - (belowThreshold ? thresholdPenalty : 0)
 * </pre>
 *
 * @param <T> the type of {@link Item} being evaluated
 */
public class WeightedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double ratingWeight;
    private final double genreMatchWeight;
    private final double thresholdPenalty;

    /**
     * Creates a fully customized weighted strategy.
     *
     * @param genreExtractor    a function used to extract the genre/category from the item
     * @param ratingWeight      multiplier applied to the item rating (must be non-negative)
     * @param genreMatchWeight  value added if the user prefers the item's genre
     * @param thresholdPenalty  penalty applied if rating < user's minimum rating
     */
    public WeightedStrategy(Function<T, String> genreExtractor,
                            double ratingWeight,
                            double genreMatchWeight,
                            double thresholdPenalty) {
        this.genreExtractor = genreExtractor;
        this.ratingWeight = ratingWeight;
        this.genreMatchWeight = genreMatchWeight;
        this.thresholdPenalty = thresholdPenalty;
    }

    /**
     * Creates a default configuration using:
     * <ul>
     *     <li>ratingWeight = 1.0</li>
     *     <li>genreMatchWeight = 2.0</li>
     *     <li>thresholdPenalty = 1.5</li>
     * </ul>
     *
     * @param genreExtractor function to extract item genre
     */
    public WeightedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 1.0, 2.0, 1.5);
    }

    /**
     * Computes the weighted score for the given item and user.
     *
     * @param item the item being scored
     * @param user the user for whom the score is generated
     * @return the computed score
     */
    @Override
    public double score(T item, User user) {
        double score = item.getRating() * ratingWeight;

        if (matchesUserGenre(item, user)) {
            score += genreMatchWeight;
        }

        if (user != null && item.getRating() < user.getMinRating()) {
            score -= thresholdPenalty;
        }

        return score;
    }

    private boolean matchesUserGenre(T item, User user) {
        if (user == null || user.getPreferredGenres() == null)
            return false;

        String genre = genreExtractor.apply(item);
        return genre != null && user.getPreferredGenres().contains(genre);
    }
}
