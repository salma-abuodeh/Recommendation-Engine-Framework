package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

public class PopularityStrategy<T extends Item> implements ScoringStrategy<T> {

    private final double exponent;

    public PopularityStrategy(double exponent) {
        this.exponent = exponent;
    }

    public PopularityStrategy() {
        this(1.5);
    }

    @Override
    public double score(T item, User user) {
        return Math.pow(item.getRating(), exponent);
    }
}
