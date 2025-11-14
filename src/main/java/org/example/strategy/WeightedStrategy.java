package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

public class WeightedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double ratingWeight;
    private final double genreMatchWeight;
    private final double thresholdPenalty;

    public WeightedStrategy(Function<T, String> genreExtractor,
                            double ratingWeight,
                            double genreMatchWeight,
                            double thresholdPenalty) {
        this.genreExtractor = genreExtractor;
        this.ratingWeight = ratingWeight;
        this.genreMatchWeight = genreMatchWeight;
        this.thresholdPenalty = thresholdPenalty;
    }

    public WeightedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 1.0, 2.0, 1.5);
    }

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
        if (user == null || user.getPreferredGenres() == null) return false;

        String genre = genreExtractor.apply(item);
        return genre != null && user.getPreferredGenres().contains(genre);
    }
}
