package org.example.util;
import org.example.model.Item;
import java.util.List;

public class Aggregates {

    private Aggregates() {}

    public static double averageRating(List<? extends Item> items) {
        return items.stream()
                .mapToDouble(Item::getRating)
                .average()
                .orElse(0.0);
    }



}
