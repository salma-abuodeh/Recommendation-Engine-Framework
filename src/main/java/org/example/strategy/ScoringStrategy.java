package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

@FunctionalInterface
public interface ScoringStrategy<T extends Item> {
    double score(T item, User user);
}
