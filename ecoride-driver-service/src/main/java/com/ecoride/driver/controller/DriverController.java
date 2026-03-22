package com.ecoride.driver.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.ecoride.driver.entity.Driver;
import com.ecoride.driver.service.DriverService;

@RestController
@RequestMapping("/drivers")
public class DriverController {

    private final DriverService service;

    public DriverController(DriverService service) {
        this.service = service;
    }

    @PostMapping
    public Driver addDriver(@RequestBody Driver driver) {
        return service.addDriver(driver);
    }

    @GetMapping("/available")
    public List<Driver> getAvailableDrivers(@RequestParam String vehicleType) {
        return service.getAvailableDrivers(vehicleType);
    }

    @PutMapping("/{id}/status")
    public Driver updateDriverStatus(@PathVariable Long id, @RequestParam boolean available) {
        return service.updateAvailability(id, available);
    }
}