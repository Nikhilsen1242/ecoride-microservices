# EcoRide Microservices Project

**EcoRide** is a microservices-based ride-hailing application built with **Spring Boot, Java 21, MySQL, and Eureka**.  
It has separate services for users, drivers, rides, authentication, API gateway, and centralized configuration for easy management.

---

## Microservices Overview

| Microservice       | Port | Description                                   |
|--------------------|------|-----------------------------------------------|
| Config Server      | 8888 | Centralized configuration for all services    |
| Eureka Server      | 8761 | Service discovery and registration            |
| API Gateway        | 8080 | Routes requests to appropriate services       |
| Auth Service       | 8082 | JWT-based authentication for users & drivers  |
| User Service       | 8081 | User registration, login, profile management  |
| Driver Service     | 8083 | Driver onboarding and availability management |
| Ride Service       | 8084 | Ride booking, tracking, and status management |

---

## Features

- **User Service**: Registration, login, profile updates  
- **Driver Service**: Driver onboarding, status updates  
- **Ride Service**: Book rides, track ride status  
- **Auth Service**: Secure JWT authentication  
- **API Gateway**: Central entry point for all requests  
- **Centralized Config Server**: Consistent configuration across services  
- **Eureka Service Discovery**: Automatic registration of services  

---

## Ride Service API Endpoints

- `POST /rides/request` – Request a new ride  
- `POST /rides/complete/{id}` – Complete a ride  
- `POST /rides/assign-pending` – Manual trigger to assign pending rides (for testing)

---

## Tech Stack

- **Backend**: Spring Boot, Java 21  
- **Database**: MySQL  
- **Authentication**: JWT  
- **Service Discovery**: Eureka  
- **Configuration**: Spring Cloud Config Server  
- **Gateway**: Spring Cloud Gateway
