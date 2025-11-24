package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.Map;

/**
 * A composite scoring strategy that combines multiple {@link ScoringStrategy}
 * implementations using weighted contributions.
 *
 * <p>This strategy enables the recommender system to merge different scoring
 * behaviors into a single aggregated score. For example, a recommendation
 * may simultaneously consider:
 * <ul>
 *     <li>Relevance to the user</li>
 *     <li>Item rating</li>
 *     <li>Genre match</li>
 *     <li>Popularity</li>
 * </ul>
 *
 * <p>Each strategy is assigned a positive weight. The final score is computed as
 * a weighted average of the individual strategy scores:
 *
 * <pre>
 * finalScore = Σ( strategyScore(item, user) × weightᵢ ) / Σ(weightᵢ )
 * </pre>
 *
 * <p>This class validates:
 * <ul>
 *     <li>That the strategy map is not null or empty</li>
 *     <li>That all weights are strictly positive</li>
 * </ul>
 *
 * @param <T> the type of {@link Item} being scored
 */
public class WeightedCompositeScoringStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Map<ScoringStrategy<T>, Double> strategiesWithWeights;

    /**
     * Constructs a weighted composite strategy.
     *
     * @param strategiesWithWeights a map of scoring strategies and their weights
     * @throws IllegalArgumentException if the map is null, empty,
     *                                  or if any weight is non-positive
     */
    public WeightedCompositeScoringStrategy(Map<ScoringStrategy<T>, Double> strategiesWithWeights) {

        if (strategiesWithWeights == null || strategiesWithWeights.isEmpty()) {
            throw new IllegalArgumentException("Strategies map cannot be empty");
        }

        if (strategiesWithWeights.values().stream().anyMatch(w -> w <= 0)) {
            throw new IllegalArgumentException("All weights must be positive.");
        }

        this.strategiesWithWeights = Map.copyOf(strategiesWithWeights);
    }

    /**
     * Computes the weighted average of all strategy scores for the given item.
     *
     * @param item the item being scored
     * @param user the user for whom the score is generated
     * @return the weighted composite score
     */
    @Override
    public double score(T item, User user) {

        double totalWeight = strategiesWithWeights.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        return strategiesWithWeights.entrySet().stream()
                .mapToDouble(entry ->
                        entry.getKey().score(item, user) * (entry.getValue() / totalWeight)
                )
                .sum();
    }
}
