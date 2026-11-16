package com.tfg.reservadeportivas.owner.dto;

import com.tfg.reservadeportivas.enums.OwneType;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;


public class OwnerUpdateRequestDto {
    private String businessName;

    private String nameIban;

    @Pattern(regexp = "^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$",
            message = "El Iban debe tener el sigiente formato ES9121000418450200051332")
    private String iban;

    @Size(min = 8, max = 10, message = "Formato inválido")
    private String nifOrCif;

    private OwneType ownerType;

    @Pattern(regexp = "^\\+?[0-9]{9,15}$",
            message = "El teléfono no tiene un formato válido")
    private String phone;

    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "El email no tiene un formato válido")
    private String email;

    public OwnerUpdateRequestDto() {
    }

    public OwnerUpdateRequestDto(String businessName, String nameIban, String iban, String nifOrCif, OwneType ownerType, String phone, String email) {
        this.businessName = businessName;
        this.nameIban = nameIban;
        this.iban = iban;
        this.nifOrCif = nifOrCif;
        this.ownerType = ownerType;
        this.phone = phone;
        this.email = email;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getNameIban() {
        return nameIban;
    }

    public void setNameIban(String nameIban) {
        this.nameIban = nameIban;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getNifOrCif() {
        return nifOrCif;
    }

    public void setNifOrCif(String nifOrCif) {
        this.nifOrCif = nifOrCif;
    }

    public OwneType getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(OwneType ownerType) {
        this.ownerType = ownerType;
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

    public void setEmail(String email) {
        this.email = email;
    }
}
