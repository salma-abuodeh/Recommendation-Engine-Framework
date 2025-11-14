package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

public class GenreFocusedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double boostFactor;
    private final double fallbackScore;

    public GenreFocusedStrategy(Function<T, String> genreExtractor,
                                double boostFactor,
                                double fallbackScore) {
        this.genreExtractor = genreExtractor;
        this.boostFactor = boostFactor;
        this.fallbackScore = fallbackScore;
    }

    public GenreFocusedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 2.0, 0.0);
    }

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
