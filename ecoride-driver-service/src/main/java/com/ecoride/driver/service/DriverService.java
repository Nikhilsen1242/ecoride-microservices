package com.ecoride.driver.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecoride.driver.entity.Driver;
import com.ecoride.driver.exception.DriverNotFoundException;
import com.ecoride.driver.repository.DriverRepository;

@Service
public class DriverService {

    private final DriverRepository repo;

    public DriverService(DriverRepository repo) {
        this.repo = repo;
    }

    public Driver addDriver(Driver driver) {
        return repo.save(driver);
    }

    public List<Driver> getAvailableDrivers(String vehicleType) {
        return repo.findByAvailableTrueAndVehicleType(vehicleType);
    }

    @Transactional
    public Driver updateAvailability(Long id, boolean available) {
        Driver driver = repo.findById(id)
                .orElseThrow(() -> new DriverNotFoundException("Driver not found with ID: " + id));

        driver.setAvailable(available);
        return repo.save(driver);
    }
}