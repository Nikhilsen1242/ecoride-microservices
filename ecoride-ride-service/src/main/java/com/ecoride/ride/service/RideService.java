package com.ecoride.ride.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecoride.ride.dto.DriverDTO;
import com.ecoride.ride.entity.Ride;
import com.ecoride.ride.exception.RideNotFoundException;
import com.ecoride.ride.exception.DriverServiceException;
import com.ecoride.ride.feign.DriverClient;
import com.ecoride.ride.repository.RideRepository;

@Service
public class RideService {

    private final RideRepository rideRepo;
    private final DriverClient driverClient;

    public RideService(RideRepository rideRepo, DriverClient driverClient) {
        this.rideRepo = rideRepo;
        this.driverClient = driverClient;
    }

    //Request Ride
    @Transactional
    public Ride requestRide(Ride ride) {

        List<DriverDTO> drivers;
        try {
            drivers = driverClient.getAvailableDrivers(ride.getVehicleType());
        } catch (Exception e) {
            throw new DriverServiceException("Driver service is unavailable");
        }

        if (drivers.isEmpty()) {
            ride.setStatus("PENDING");
            return rideRepo.save(ride);
        }

        DriverDTO nearest = findNearestDriver(drivers, ride);

        assignDriverToRide(ride, nearest);

        return rideRepo.save(ride);
    }

    //Complete Ride
    @Transactional
    public Ride completeRide(Long rideId) {

        Ride ride = rideRepo.findById(rideId)
                .orElseThrow(() -> new RideNotFoundException("Ride not found with ID: " + rideId));

        ride.setStatus("COMPLETED");

        try {
            if (ride.getDriverId() != null) {
                driverClient.updateDriverStatus(ride.getDriverId(), true);
            }
        } catch (Exception e) {
            throw new DriverServiceException("Failed to update driver status");
        }

        return rideRepo.save(ride);
    }

    //Auto assign pending rides
    @Scheduled(fixedDelay = 5000)
    @Transactional
    public void assignPendingRides() {

        List<Ride> pendingRides = rideRepo.findByStatus("PENDING");

        for (Ride ride : pendingRides) {

            List<DriverDTO> drivers;

            try {
                drivers = driverClient.getAvailableDrivers(ride.getVehicleType());
            } catch (Exception e) {
                throw new DriverServiceException("Driver service unavailable during scheduling");
            }

            if (drivers.isEmpty()) continue;

            DriverDTO nearest = findNearestDriver(drivers, ride);

            assignDriverToRide(ride, nearest);

            rideRepo.save(ride);
        }
    }

    // Find nearest driver
    private DriverDTO findNearestDriver(List<DriverDTO> drivers, Ride ride) {
        return drivers.stream()
                .min(Comparator.comparing(d ->
                        distance(ride.getPickupLat(), ride.getPickupLng(),
                                 d.getLatitude(), d.getLongitude())))
                .orElseThrow(() -> new RuntimeException("No drivers found"));
    }

    //Assign driver
    private void assignDriverToRide(Ride ride, DriverDTO driver) {

        ride.setDriverId(driver.getId());
        ride.setStatus("ACCEPTED");

        try {
            driverClient.updateDriverStatus(driver.getId(), false);
        } catch (Exception e) {
            throw new DriverServiceException("Failed to update driver availability");
        }

        double dist = distance(ride.getPickupLat(), ride.getPickupLng(),
                               ride.getDropLat(), ride.getDropLng());

        ride.setFare(calculateFare(dist, ride.getVehicleType()));
    }

    //Distance
    private double distance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371;
        double latDistance = Math.toRadians(lat2 - lat1);
        double lonDistance = Math.toRadians(lon2 - lon1);

        double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

    private double calculateFare(double distance, String vehicleType) {
        double rate = "BIKE".equalsIgnoreCase(vehicleType) ? 5 : 10;
        return 20 + (distance * rate);
    }
}