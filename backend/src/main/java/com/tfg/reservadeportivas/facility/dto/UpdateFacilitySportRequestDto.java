package com.tfg.reservadeportivas.facility.dto;

import com.tfg.reservadeportivas.address.dto.AddressRequestDto;
import com.tfg.reservadeportivas.enums.SportType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class UpdateFacilitySportRequestDto {

    private String name;
    private String description;
    private SportType sportType;
    private Integer ability;
    private BigDecimal pricePerHour;
    private AddressRequestDto address;

    public UpdateFacilitySportRequestDto(String name, String description, SportType sportType, Integer ability,
                                         BigDecimal pricePerHour, AddressRequestDto address) {
        this.name = name;
        this.description = description;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.address = address;
    }

    public UpdateFacilitySportRequestDto() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SportType getSportType() {
        return sportType;
    }

    public void setSportType(SportType sportType) {
        this.sportType = sportType;
    }

    public Integer getAbility() {
        return ability;
    }

    public void setAbility(Integer ability) {
        this.ability = ability;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public AddressRequestDto getAddress() {
        return address;
    }

    public void setAddress(AddressRequestDto address) {
        this.address = address;
    }

}
