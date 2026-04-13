package models;

public class RestaurantManager{
    public String managerId;
    public String name;
    public String contactNumber;

    public RestaurantManager(String managerId, String name, String contactNumber) {
        this.managerId = managerId;
        this.name = name;
        this.contactNumber = contactNumber;
    }

    // Getters
    public String getManagerId() { return managerId; }
    public String getName() { return name; }
    public String getContactNumber() { return contactNumber; }
}