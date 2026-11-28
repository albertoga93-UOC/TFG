package com.tfg.reservadeportivas.admin.dto;

public class FacilitiesAdmindResponseDto {
    private Long id;

    private String name;

    private String city;

    private String ownerName;

    private String ownerPhone;

    private String ownerMail;

    public FacilitiesAdmindResponseDto(Long id, String name, String city, String ownerName, String ownerPhone, String ownerMail) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.ownerName = ownerName;
        this.ownerPhone = ownerPhone;
        this.ownerMail = ownerMail;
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
}
