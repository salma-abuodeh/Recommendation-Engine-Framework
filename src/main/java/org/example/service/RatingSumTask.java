package org.example.service;

import org.example.model.Item;

import java.util.List;
import java.util.concurrent.RecursiveTask;

public class RatingSumTask<T extends Item> extends RecursiveTask<Double> {

    private final int threshold;
    private final List<T> items;
    private final int start;
    private final int end;

    public RatingSumTask(List<T> items, int start, int end) {
        this(items, start, end, 10);
    }

    public RatingSumTask(List<T> items, int start, int end, int threshold) {
        this.items = items;
        this.start = start;
        this.end = end;
        this.threshold = threshold;
    }

    @Override
    protected Double compute() {
        int length = end - start;

        if (length <= threshold) {
            return items.subList(start, end)
                    .stream()
                    .mapToDouble(Item::getRating)
                    .sum();
        }

        int mid = start + length / 2;

        RatingSumTask<T> leftTask = new RatingSumTask<>(items, start, mid, threshold);
        RatingSumTask<T> rightTask = new RatingSumTask<>(items, mid, end, threshold);

        invokeAll(leftTask, rightTask);

        return leftTask.join() + rightTask.join();
    }
}
