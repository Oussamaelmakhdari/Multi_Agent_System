package com.fooddelivery.model;

import java.io.Serializable;

public class Location implements Serializable {
    private final double latitude;
    private final double longitude;
    private final String address;

    public Location(double latitude, double longitude, String address) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.address = address;
    }

    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    public String getAddress() { return address; }

    public double distanceTo(Location other) {
        // Simple Euclidean distance calculation
        // In a real system, you would use a proper geospatial calculation
        double latDiff = this.latitude - other.latitude;
        double lonDiff = this.longitude - other.longitude;
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff);
    }

    @Override
    public String toString() {
        return String.format("%s (%.6f, %.6f)", address, latitude, longitude);
    }
} 