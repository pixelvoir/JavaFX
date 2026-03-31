package com.hotelmanagement;


public enum RoomType {
    SINGLE("Single Bed"),
    DOUBLE("Double Bed"),
    DELUXE("Deluxe Suite"),
    SUITE("Presidential Suite");

    private final String description;

    RoomType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return this.name();
    }
}
