package com.ecoride.ride.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DriverDTO {

    private Long id;
    private String name;
    private String vehicleType;
    private boolean available;
    private double latitude;
    private double longitude;
}