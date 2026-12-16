package com.tfg.reservadeportivas.address.dto;

import com.tfg.reservadeportivas.enums.RoadType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class AddressRequestDto {

    @NotBlank(message = "La calle es obligatoria")
    private String street;

    @NotBlank(message = "El número es obligatorio, en caso de no posseer número introduzca s/n")
    private String number;

    @NotNull(message = "El tipo de vía es obligatorio")
    private RoadType roadType;

    @NotBlank(message = "La ciudad es obligatoria")
    private String city;

    @NotBlank(message = "El codigo postal es obligatorio")
    private String postalCode;

    public AddressRequestDto(String street, String city, String postalCode, String number, RoadType roadType) {
        this.street = street;
        this.city = city;
        this.postalCode = postalCode;
        this.number = number;
        this.roadType = roadType;
    }

    public AddressRequestDto() {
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

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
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
}
