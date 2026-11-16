package com.tfg.reservadeportivas.address.dto;

import com.tfg.reservadeportivas.enums.RoadType;

public class AddressResponseDto {

    private String street;

    private String city;

    private String number;

    private String postalCode;

    private String roadType;

    public AddressResponseDto(String street, String city, String number, String postalCode, String roadType) {
        this.street = street;
        this.city = city;
        this.number = number;
        this.postalCode = postalCode;
        this.roadType = roadType;
    }

    public AddressResponseDto() {
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getRoadType() {
        return roadType;
    }

    public void setRoadType(String roadType) {
        this.roadType = roadType;
    }
}
