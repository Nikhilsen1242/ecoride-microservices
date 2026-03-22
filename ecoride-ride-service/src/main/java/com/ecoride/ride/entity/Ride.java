package com.ecoride.ride.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "rides")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long driverId;

    private String vehicleType;

    private double pickupLat;
    private double pickupLng;

    private double dropLat;
    private double dropLng;

    private double fare;

    private String status;
}