package com.tfg.reservadeportivas.address.dto;

import com.tfg.reservadeportivas.enums.RoadType;


public class AddressUpdateRequestDto {
    private String street;

    private String number;

    private RoadType roadType;

    private String city;

    private String postalCode;

    public AddressUpdateRequestDto() {
    }

    public AddressUpdateRequestDto(String street, RoadType roadType, String number, String city, String postalCode) {
        this.street = street;
        this.roadType = roadType;
        this.number = number;
        this.city = city;
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public RoadType getRoadType() {
        return roadType;
    }

    public void setRoadType(RoadType roadType) {
        this.roadType = roadType;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
