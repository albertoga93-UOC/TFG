package com.tfg.reservadeportivas.owner.dto;


public class OwnerResponseDto {

    private String ownerType;

    private String nifOrCif;

    private String businessName;

    private String phone;

    private String email;

    private String name;

    public OwnerResponseDto(String ownerType, String nifOrCif, String businessName, String phone, String email, String name) {
        this.ownerType = ownerType;
        this.nifOrCif = nifOrCif;
        this.businessName = businessName;
        this.phone = phone;
        this.email = email;
        this.name = name;
    }

    public OwnerResponseDto() {
    }

    public String getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(String ownerType) {
        this.ownerType = ownerType;
    }

    public String getNifOrCif() {
        return nifOrCif;
    }

    public void setNifOrCif(String nifOrCif) {
        this.nifOrCif = nifOrCif;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
}
