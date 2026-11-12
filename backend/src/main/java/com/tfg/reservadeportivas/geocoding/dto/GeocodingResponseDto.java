package com.tfg.reservadeportivas.geocoding.dto;

public class GeocodingResponseDto {

    private String lat;
    private String lon;

    public GeocodingResponseDto() {
    }

    public GeocodingResponseDto(String lat, String lon) {
        this.lat = lat;
        this.lon = lon;
    }

    public String getLat() {
        return lat;
    }

    public void setLat(String lat) {
        this.lat = lat;
    }

    public String getLon() {
        return lon;
    }

    public void setLon(String lon) {
        this.lon = lon;
    }
}