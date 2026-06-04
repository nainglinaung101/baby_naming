package com.example.babynames;

public class FeedItem {
    private String name;
    private String action;
    private boolean favourite; // track icon state

    public FeedItem(String name, String action) {
        this.name = name;
        this.action = action;
        this.favourite = false; // default not favourite
    }

    public String getName() {
        return name;
    }

    public String getAction() {
        return action;
    }

    public boolean isFavourite() {
        return favourite;
    }

    public void setFavourite(boolean favourite) {
        this.favourite = favourite;
    }
}
