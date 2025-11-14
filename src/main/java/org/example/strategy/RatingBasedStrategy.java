package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

public class RatingBasedStrategy<T extends Item> implements ScoringStrategy<T> {

    @Override
    public double score(T item, User user) {
        return item.getRating();
    }
}