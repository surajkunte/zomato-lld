package models;

import java.util.List;
import java.util.ArrayList;

public class Restaurant{
    String restaurantId;
    String name;
    Address address;
    List<Item> menu;
    boolean isOpen;

    public Restaurant(String restaurantId, String name, Address address) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.address = address;
        this.menu = new ArrayList<>();
        this.isOpen = true;
    }

    public List<Item> getMenu() {
        return menu;
    }

    public void addItem(Item item) {
        menu.add(item);
    }

    // Getters
    public String getRestaurantId() { return restaurantId; }
    public String getName() { return name; }
    public Address getAddress() { return address; }
    public boolean isOpen() { return isOpen; }
    public void setOpen(boolean open) { isOpen = open; }
}