package models;

import java.util.HashMap;
import java.util.Map;

public class Cart{
    Map<Item, Integer> items;

    public Cart() {
        this.items = new HashMap<>();
    }

    public void addItem(Item item, int quantity) {
        items.put(item, items.getOrDefault(item, 0) + quantity);
    }

    public void removeItem(Item item) {
        items.remove(item);
    }

    public double getTotalAmount() {
        double total = 0.0;
        for (Map.Entry<Item, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public Map<Item, Integer> getItems() {
        return items;
    }
}                         