package org.example.strategy;

import org.example.model.Item;
import org.example.model.User;

import java.util.function.Function;

public class BalancedStrategy<T extends Item> implements ScoringStrategy<T> {

    private final Function<T, String> genreExtractor;
    private final double genreBonus;
    private final double passBonus;
    private final double failPenalty;
    private final boolean clampToFive;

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

    public BalancedStrategy(Function<T, String> genreExtractor) {
        this(genreExtractor, 1.0, 0.5, -0.5, true);
    }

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

    private boolean matchesUserGenre(T item, User user) {
        if (user == null || user.getPreferredGenres() == null) return false;

        String genre = genreExtractor.apply(item);
        return genre != null && user.getPreferredGenres().contains(genre);
    }
}
