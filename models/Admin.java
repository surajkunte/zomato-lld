package models;

import java.util.List;
import java.util.ArrayList;

public class Admin {
    public String name;
    private List<City> cities;

    public Admin(String name) {
        this.name = name;
        this.cities = new ArrayList<>();
    }

    public void addCity(City city) {
        cities.add(city);
    }

    public List<City> getCities() {
        return cities;
    }
}
