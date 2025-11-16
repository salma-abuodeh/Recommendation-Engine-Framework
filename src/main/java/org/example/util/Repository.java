package org.example.util;


import org.example.model.Item;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends Item > {

    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }


    public void addAll(Collection<? extends T> newItems) {
        items.addAll(newItems);
    }

    public Optional<T> findById(String id) {
        return items.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }


    public List<T> findAll() {
        return new ArrayList<>(items);
    }



    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
    public List<T> filterByTitleContains(String keyword) {
        return items.stream()
                .filter(i -> i.getTitle().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<T> filterByMinRating(double rating) {
        return items.stream()
                .filter(i -> i.getRating() >= rating)
                .collect(Collectors.toList());
    }

    public List<T> filterByRatingRange(double min, double max) {
        return items.stream()
                .filter(i -> i.getRating() >= min && i.getRating() <= max)
                .collect(Collectors.toList());
    }

    public List<T> sortByRatingDesc() {
        return items.stream()
                .sorted(Comparator.comparingDouble(Item::getRating).reversed())
                .collect(Collectors.toList());
    }

    public List<T> sortByTitleAsc() {
        return items.stream()
                .sorted(Comparator.comparing(Item::getTitle))
                .collect(Collectors.toList());
    }

    public List<T> topN(int n) {
        return items.stream()
                .sorted(Comparator.comparingDouble(Item::getRating).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }
    public List<T> filterAll(Predicate<T>... predicates) {
        return items.stream()
                .filter(Arrays.stream(predicates).reduce(x -> true, Predicate::and))
                .collect(Collectors.toList());
    }
}