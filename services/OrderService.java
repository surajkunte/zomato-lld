package services;

import models.*;
import enums.OrderStatus;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class OrderService {
    private List<Order> orders;
    private List<Driver> drivers;

    public OrderService() {
        this.orders = new ArrayList<>();
        this.drivers = new ArrayList<>();
    }

    public Order placeOrder(User user, Restaurant restaurant, Map<Item, Integer> items) {
        String orderId = "ORD" + System.currentTimeMillis();
        Order order = new Order(items, user, restaurant, orderId);
        orders.add(order);
        assignDriver(order);
        return order;
    }

    private void assignDriver(Order order) {
        // Simple logic to assign nearest available driver
        Driver assignedDriver = null;
        double minDistance = Double.MAX_VALUE;
        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                double distance = driver.getLocation().distanceTo(order.getRestaurant().getAddress().getLocation()); // Assuming Address has Location
                if (distance < minDistance) {
                    minDistance = distance;
                    assignedDriver = driver;
                }
            }
        }
        if (assignedDriver != null) {
            assignedDriver.assignOrder(order);
            order.setDriver(assignedDriver);
            order.updateStatus(OrderStatus.OUT_FOR_DELIVERY);
        }
    }

    public void updateOrderStatus(String orderId, OrderStatus status) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                order.updateStatus(status);
                break;
            }
        }
    }

    public Order getOrder(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }
}