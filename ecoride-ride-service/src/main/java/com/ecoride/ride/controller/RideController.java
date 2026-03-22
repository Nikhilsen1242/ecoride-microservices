package com.ecoride.ride.controller;

import org.springframework.web.bind.annotation.*;
import com.ecoride.ride.entity.Ride;
import com.ecoride.ride.service.RideService;

@RestController
@RequestMapping("/rides")
public class RideController {

    private final RideService service;

    public RideController(RideService service) {
        this.service = service;
    }

    @PostMapping("/request")
    public Ride requestRide(@RequestBody Ride ride) {
        return service.requestRide(ride);
    }

    @PostMapping("/complete/{id}")
    public Ride completeRide(@PathVariable Long id) {
        return service.completeRide(id);
    }

    // Manual trigger for testing pending
    @PostMapping("/assign-pending")
    public String assignPending() {
        service.assignPendingRides();
        return "Checked pending rides";
    }
}