package com.example.openstreetmappractica;

import org.osmdroid.util.GeoPoint;

public class SearchLocation {
    private String name;
    private String displayName;
    private String country;
    private String state;
    private GeoPoint location;
    private String type; // city, country, landmark, etc.

    public SearchLocation(String name, String displayName, String country, String state, GeoPoint location, String type) {
        this.name = name;
        this.displayName = displayName;
        this.country = country;
        this.state = state;
        this.location = location;
        this.type = type;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public GeoPoint getLocation() {
        return location;
    }

    public void setLocation(GeoPoint location) {
        this.location = location;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return displayName;
    }

    public String getFullDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(name);
        if (state != null && !state.isEmpty()) {
            sb.append(", ").append(state);
        }
        if (country != null && !country.isEmpty()) {
            sb.append(", ").append(country);
        }
        return sb.toString();
    }
}
