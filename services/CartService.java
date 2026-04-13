package services;

import java.util.List;
import models.Item;

public class CartService{
    public static double calculateCartTotal(List<Item> cartItems){
        double total = 0.0;
        for(Item item : cartItems){
            total += item.getPrice();
        }
        return total;
    }
}