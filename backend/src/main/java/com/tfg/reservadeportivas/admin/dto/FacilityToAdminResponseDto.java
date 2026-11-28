package com.tfg.reservadeportivas.admin.dto;

import java.math.BigDecimal;

public class FacilityToAdminResponseDto {
    private Long id;

    private String name;

    private String description;

    private String city;

    private String ownerName;

    private String ownerPhone;

    private String ownerMail;

    private String sportType;

    private int ability;

    private BigDecimal pricePerHour;

    private int minDuration;

    public FacilityToAdminResponseDto(Long id, String name, String description, String city, String ownerName,
                                      String ownerPhone, String ownerMail, String sportType, int ability, BigDecimal pricePerHour,
                                      int minDuration) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.city = city;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.ownerMail = ownerMail;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.minDuration = minDuration;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getOwnerPhone() {
        return ownerPhone;
    }

    public void setOwnerPhone(String ownerPhone) {
        this.ownerPhone = ownerPhone;
    }

    public String getOwnerMail() {
        return ownerMail;
    }

    public void setOwnerMail(String ownerMail) {
        this.ownerMail = ownerMail;
    }

    public String getSportType() {
        return sportType;
    }

    public void setSportType(String sportType) {
        this.sportType = sportType;
    }

    public int getAbility() {
        return ability;
    }

    public void setAbility(int ability) {
        this.ability = ability;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public int getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(int minDuration) {
        this.minDuration = minDuration;
    }
}
