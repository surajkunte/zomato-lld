package models;

import enums.OrderStatus;
import java.util.Map;

public class Order{
    String orderId;
    User user;
    Restaurant restaurant;
    Map<Item, Integer> items;
    double totalAmount;
    OrderStatus orderStatus;
    Driver driver;

    public Order(Map<Item, Integer> items, User user, Restaurant restaurant, String orderId) {
        this.items = items;
        this.user = user;
        this.restaurant = restaurant;
        this.orderId = orderId;
        this.orderStatus = OrderStatus.PLACED;
        this.totalAmount = calculateTotal();
    }

    private double calculateTotal() {
        double total = 0.0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void updateStatus(OrderStatus newStatus) {
        this.orderStatus = newStatus;
    }

    // Getters
    public String getOrderId() { return orderId; }
    public User getUser() { return user; }
    public Restaurant getRestaurant() { return restaurant; }
    public Map<Item, Integer> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public Driver getDriver() { return driver; }
    public void setDriver(Driver driver) { this.driver = driver; }
}