package org.example.model;

import java.io.Serializable;

/**
 * Represents a generic item that can be rated and recommended to a user.
 * This abstract class defines shared attributes and behavior for all
 * recommendable items such as books, movies, or courses.
 * <p>
 * Subclasses must implement the {@link #relevance(User)} method to compute
 * how relevant the item is to a specific user.
 */
public abstract class Item implements Serializable {

    /** Serialization identifier for version compatibility. */
    private static final long serialVersionUID = 1L;

    /** Unique identifier for the item. */
    private final String id;

    /** Title or name of the item. */
    private final String title;

    /** Average rating associated with the item. */
    private final double rating;

    /**
     * Constructs a new Item with the provided attributes.
     *
     * @param id      the unique identifier of the item
     * @param title   the title or name of the item
     * @param rating  the average rating of the item
     */
    protected Item(String id, String title, double rating) {
        this.id = id;
        this.title = title;
        this.rating = rating;
    }

    /**
     * Returns the unique identifier of the item.
     *
     * @return the item ID
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the title of the item.
     *
     * @return the item title
     */
    public String getTitle() {
        return title;
    }

    /**
     * Returns the average rating of the item.
     *
     * @return the rating value
     */
    public double getRating() {
        return rating;
    }

    /**
     * Computes how relevant this item is to the specified user.
     * Subclasses determine the scoring logic depending on item type.
     *
     * @param user1 the user for whom relevance should be evaluated
     * @return a numeric score representing item relevance
     */
    public abstract double relevance(User user1);
}
