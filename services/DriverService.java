package services;

import models.Driver;
import java.util.List;
import java.util.ArrayList;

public class DriverService {
    private List<Driver> drivers;

    public DriverService() {
        this.drivers = new ArrayList<>();
    }

    public void addDriver(Driver driver) {
        drivers.add(driver);
    }

    public List<Driver> getAvailableDrivers() {
        List<Driver> available = new ArrayList<>();
        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                available.add(driver);
            }
        }
        return available;
    }

    public Driver getDriverById(String driverId) {
        for (Driver driver : drivers) {
            if (driver.getId().equals(driverId)) {
                return driver;
            }
        }
        return null;
    }
}