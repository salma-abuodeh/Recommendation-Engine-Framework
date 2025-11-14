package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.Map;

public class WeightedCompositeScoringStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Map<ScoringStrategy<T>, Double> strategiesWithWeights;

    public WeightedCompositeScoringStrategy(Map<ScoringStrategy<T>, Double> strategiesWithWeights) {

        if (strategiesWithWeights == null || strategiesWithWeights.isEmpty()) {
            throw new IllegalArgumentException("Strategies map cannot be empty");
        }

        if (strategiesWithWeights.values().stream().anyMatch(w -> w <= 0)) {
            throw new IllegalArgumentException("All weights must be positive.");
        }

        this.strategiesWithWeights = Map.copyOf(strategiesWithWeights);
    }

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
