package com.ecoride.ride.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import com.ecoride.ride.dto.DriverDTO;

@FeignClient(name = "ecoride-driver-service", fallback = DriverClientFallback.class)
public interface DriverClient {

    @GetMapping("/drivers/available")
    List<DriverDTO> getAvailableDrivers(@RequestParam String vehicleType);

    @PutMapping("/drivers/{id}/status")
    void updateDriverStatus(@PathVariable Long id,
                            @RequestParam boolean available);
}

@Component
class DriverClientFallback implements DriverClient {
    @Override
    public List<DriverDTO> getAvailableDrivers(String vehicleType) {
        return List.of();  //safe fallback
    }

    @Override
    public void updateDriverStatus(Long id, boolean available) {
        System.err.println("Driver service down (fallback)");
    }
}