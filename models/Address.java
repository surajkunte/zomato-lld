package models;

public class Address {
    String city;
    String state;
    String pinCode;
    Location location;

    public Address(String city, String state, String pinCode, Location location) {
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
        this.location = location;
    }

    // Getters
    public String getCity() { return city; }
    public String getState() { return state; }
    public String getPinCode() { return pinCode; }
    public Location getLocation() { return location; }
}
