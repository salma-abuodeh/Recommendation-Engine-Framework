package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

/**
 * A functional interface representing a scoring strategy used by the
 * recommendation engine. Implementations define how an {@link Item}
 * is scored for a specific {@link User}, enabling flexible and
 * pluggable recommendation behaviors.
 *
 * <p>This interface allows the recommender to switch between
 * multiple scoring techniques at runtime, such as:
 * <ul>
 *     <li>Relevance-based scoring</li>
 *     <li>Rating-based scoring</li>
 *     <li>Genre-focused scoring</li>
 *     <li>Weighted or composite scoring strategies</li>
 *     <li>Popularity or balanced scoring</li>
 * </ul>
 *
 * <p>Because it is annotated with {@code @FunctionalInterface},
 * scoring strategies can be implemented using lambdas or method
 * references, supporting clean and modular design.
 *
 * @param <T> the type of {@link Item} to score
 */
@FunctionalInterface
public interface ScoringStrategy<T extends Item> {

    /**
     * Computes a numerical score for a given item based on the
     * user's preferences or other criteria defined by the strategy.
     *
     * @param item the item being evaluated
     * @param user the user for whom the score is calculated
     * @return the numerical score assigned to the item
     */
    double score(T item, User user);
}
