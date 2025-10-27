package com.example.openstreetmappractica;

import org.osmdroid.util.GeoPoint;

public class LocationData {
    private String name;
    private GeoPoint location;
    private long timestamp;

    public LocationData(String name, GeoPoint location) {
        this.name = name;
        this.location = location;
        this.timestamp = System.currentTimeMillis();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public GeoPoint getLocation() {
        return location;
    }

    public void setLocation(GeoPoint location) {
        this.location = location;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return name;
    }
}
