package com.ecoride.driver.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecoride.driver.entity.Driver;

public interface DriverRepository extends JpaRepository<Driver, Long> {

    List<Driver> findByAvailableTrueAndVehicleType(String vehicleType);
}