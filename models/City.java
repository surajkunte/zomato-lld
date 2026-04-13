package models;

public class City {
    public String cityId;
    public String name;
    
    public City(String name) {
        this.name = name;
        cityId = "C" + System.currentTimeMillis(); // Simple unique ID generation
    }
}