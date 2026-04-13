package models;

import models.Location;

public class Driver{
    String id;
    String name;
    boolean isAvailable;
    Location location;

    public Driver(String id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.isAvailable = true;
    }

    public void assignOrder(Order order) {
        // Logic to assign order
        this.isAvailable = false;
    }

    // Getters and setters
    public String getId() { return id; }
    public String getName() { return name; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
}