package org.example.service;

import org.example.model.Item;

import java.util.List;
import java.util.concurrent.RecursiveTask;

/**
 * A Fork/Join task that computes the sum of ratings for a list of items in parallel.
 * <p>
 * This task recursively splits the input list into smaller sub-ranges until the range size
 * is small enough (based on the {@code threshold}) to be processed sequentially.
 * It is used by the recommender system to efficiently compute the total rating
 * of large item collections using parallelism.
 *
 * @param <T> the type of items, extending {@link Item}
 */
public class RatingSumTask<T extends Item> extends RecursiveTask<Double> {

    /** Minimum number of elements required before splitting the task further. */
    private final int threshold;

    /** The list of items whose ratings will be summed. */
    private final List<T> items;

    /** Start index (inclusive) of the range to process. */
    private final int start;

    /** End index (exclusive) of the range to process. */
    private final int end;

    /**
     * Creates a new RatingSumTask with a default threshold of 10 items.
     *
     * @param items the list of items
     * @param start the starting index (inclusive)
     * @param end   the ending index (exclusive)
     */
    public RatingSumTask(List<T> items, int start, int end) {
        this(items, start, end, 10);
    }

    /**
     * Creates a new RatingSumTask with a custom threshold.
     *
     * @param items     the list of items to process
     * @param start     the starting index (inclusive)
     * @param end       the ending index (exclusive)
     * @param threshold the minimum chunk size before using recursion
     */
    public RatingSumTask(List<T> items, int start, int end, int threshold) {
        this.items = items;
        this.start = start;
        this.end = end;
        this.threshold = threshold;
    }

    /**
     * Computes the sum of ratings in this range.
     * <p>
     * If the range size is less than or equal to the threshold,
     * it performs a direct sequential sum. Otherwise, it splits the task
     * into two sub-tasks and computes them in parallel.
     *
     * @return the sum of ratings for the assigned range
     */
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
