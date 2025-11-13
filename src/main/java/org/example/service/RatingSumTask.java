package org.example.service;

import org.example.model.Item;
import java.util.List;
import java.util.concurrent.RecursiveTask;

public class RatingSumTask<T extends Item> extends RecursiveTask<Double> {

    private static final int THRESHOLD = 10;
    private final List<T> items;
    private final int start;
    private final int end;

    public RatingSumTask(List<T> items, int start, int end) {
        this.items = items;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Double compute() {
        int length = end - start;

        if (length <= THRESHOLD) {
            return items.subList(start, end)
                    .stream()
                    .mapToDouble(Item::getRating)
                    .sum();
        }

        int mid = start + length / 2;
        RatingSumTask<T> left = new RatingSumTask<>(items, start, mid);
        RatingSumTask<T> right = new RatingSumTask<>(items, mid, end);

        left.fork();
        double rightResult = right.compute();
        double leftResult = left.join();

        return leftResult + rightResult;
    }
}
