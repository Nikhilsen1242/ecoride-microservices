package com.ecoride.ride.exception;

public class NoDriverAvailableException extends RuntimeException {
    public NoDriverAvailableException(String msg) {
        super(msg);
    }
}
