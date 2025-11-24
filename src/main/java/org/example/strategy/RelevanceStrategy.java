package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

/**
 * A scoring strategy that delegates all scoring logic to the item's
 * own {@link Item#relevance(User)} implementation.
 * <p>
 * This strategy allows each item type (Book, Movie, Course, etc.)
 * to define its own domain-specific relevance logic while keeping
 * the strategy system flexible and extensible.
 * <br><br>
 * It is useful when:
 * <ul>
 *     <li>You want item-specific relevance rules</li>
 *     <li>You want personalization based on user preferences</li>
 *     <li>You want different Item subclasses to provide their own scoring behavior</li>
 * </ul>
 *
 * @param <T> the type of {@link Item} that supports relevance scoring
 */
public class RelevanceStrategy<T extends Item> implements ScoringStrategy<T> {

    /**
     * Computes the score of the given item by calling its
     * {@link Item#relevance(User)} method.
     *
     * @param item the item to score
     * @param user the user for whom the score is being calculated
     * @return the relevance score of the item
     */
    @Override
    public double score(T item, User user) {
        return item.relevance(user);
    }
}
