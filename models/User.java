package models;

public class User {
    String userId;
    String name;
    String contactNumber;
    Address address;
    Cart cart;

    public User(String userId, String name, String contactNumber, Address address) {
        this.userId = userId;
        this.name = name;
        this.contactNumber = contactNumber;
        this.address = address;
        this.cart = new Cart();
    }

    public void addToCart(Item item, int quantity) {
        cart.addItem(item, quantity);
    }

    public void placeOrder() {
        // Logic to place order
        // This would interact with OrderService
    }

    // Getters
    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
    public Address getAddress() { return address; }
    public Cart getCart() { return cart; }
}