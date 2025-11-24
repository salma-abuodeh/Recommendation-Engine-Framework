package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

/**
 * A balanced scoring strategy that combines item rating, user genre preference,
 * and rating thresholds into a single composite score.
 * <p>
 * This strategy adjusts an item's base rating using:
 * <ul>
 *     <li><b>Genre bonus</b> — added when the item matches one of the user's preferred genres.</li>
 *     <li><b>Pass bonus</b> — added when the item's rating meets or exceeds the user's minimum rating.</li>
 *     <li><b>Fail penalty</b> — applied when the item's rating is below the user’s minimum rating.</li>
 *     <li><b>Optional clamping</b> — ensures the final score remains within the range 0.0 to 5.0.</li>
 * </ul>
 * This strategy aims to maintain balance between user preferences and objective ratings,
 * ensuring more personalized yet stable recommendations.
 *
 * @param <T> the type of Item being scored
 */
public class BalancedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double genreBonus;
    private final double passBonus;
    private final double failPenalty;
    private final boolean clampToFive;

    /**
     * Creates a fully customizable BalancedStrategy.
     *
     * @param genreExtractor function that extracts the genre/category from an item
     * @param genreBonus     bonus applied when the item's genre matches user preferences
     * @param passBonus      bonus applied when the item meets the user's minimum rating
     * @param failPenalty    penalty applied when the item fails the user's minimum rating
     * @param clampToFive    whether the final score should be clamped to the range [0, 5]
     */
    public BalancedStrategy(Function<T, String> genreExtractor,
                            double genreBonus,
                            double passBonus,
                            double failPenalty,
                            boolean clampToFive) {
        this.genreExtractor = genreExtractor;
        this.genreBonus = genreBonus;
        this.passBonus = passBonus;
        this.failPenalty = failPenalty;
        this.clampToFive = clampToFive;
    }

    /**
     * Creates a BalancedStrategy with default values:
     * <ul>
     *     <li>genreBonus = 1.0</li>
     *     <li>passBonus = 0.5</li>
     *     <li>failPenalty = -0.5</li>
     *     <li>clampToFive = true</li>
     * </ul>
     *
     * @param genreExtractor function to extract genre/category from items
     */
    public BalancedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 1.0, 0.5, -0.5, true);
    }

    /**
     * Computes the final score for an item based on rating, preferences, and thresholds.
     *
     * @param item the item being evaluated
     * @param user the user for whom recommendations are generated
     * @return the computed score, optionally clamped between 0.0 and 5.0
     */
    @Override
    public double score(T item, User user) {
        double score = item.getRating();

        if (matchesUserGenre(item, user)) {
            score += genreBonus;
        }

        if (user != null && item.getRating() >= user.getMinRating()) {
            score += passBonus;
        } else {
            score += failPenalty;
        }

        if (clampToFive) {
            score = Math.max(0.0, Math.min(5.0, score));
        }

        return score;
    }

    /**
     * Checks whether the item's genre is one of the user's preferred genres.
     *
     * @param item the item being evaluated
     * @param user the user whose preferences are considered
     * @return true if the item's genre matches the user's preference list
     */
    private boolean matchesUserGenre(T item, User user) {
        if (user == null || user.getPreferredGenres() == null) return false;

        String genre = genreExtractor.apply(item);
        return genre != null && user.getPreferredGenres().contains(genre);
    }
}
