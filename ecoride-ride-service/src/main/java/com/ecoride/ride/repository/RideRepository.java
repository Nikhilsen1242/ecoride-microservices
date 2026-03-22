package com.ecoride.ride.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ecoride.ride.entity.Ride;

public interface RideRepository extends JpaRepository<Ride, Long> {
    List<Ride> findByStatus(String status);
}