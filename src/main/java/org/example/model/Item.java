package org.example.model;


import java.io.Serializable;

public abstract class Item implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String id;
    private final String title;
    private final double rating; // average rating

    protected Item(String id, String title, double rating) {
        this.id = id;
        this.title = title;
        this.rating = rating;
    }
    public String getId(){ return id; }
    public String getTitle(){ return title; }
    public double getRating(){ return rating; }

    public abstract double relevance(User user1);

}
