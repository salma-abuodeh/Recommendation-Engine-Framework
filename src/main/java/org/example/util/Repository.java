package org.example.util;



import org.example.model.Item;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends Item> {

    private final List<T> items = new ArrayList<>();


    public void add(T item) {
        items.add(item);
    }


    public void addAll(Collection<T> newItems) {
        items.addAll(newItems);
    }




}