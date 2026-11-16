package com.tfg.reservadeportivas.owner.dto;

import com.tfg.reservadeportivas.enums.OwneType;
import jakarta.validation.constraints.*;

public class OwnerRequestDto {

    private String businessName;

    @NotBlank(message = "El titular de la cuenta es obligatorio")
    private String nameIban;

    @NotBlank(message = "El Iban es obligatorio")
    @Pattern(regexp = "^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$",
    message = "El Iban debe tener el sigiente formato ES9121000418450200051332")
    private String iban;

    @NotBlank(message = "El documento identificador es obligatorio")
    @Size(min = 9, max = 9, message = "Formato inválido")
    private String nifOrCif;

    @NotNull(message = "El tipo de propietario es obligatorio")
    private OwneType ownerType;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^\\+?[0-9]{9,15}$",
            message = "El teléfono no tiene un formato válido")
    private String phone;

    @Email(message = "El formato del email no es válido")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "El email no tiene un formato válido")
    private String email;

    public OwnerRequestDto() {
    }

    public OwnerRequestDto(String businessName, String nameIban, String nifOrCif, String iban, OwneType ownerType,
                           String phone, String email) {
        this.businessName = businessName;
        this.nameIban = nameIban;
        this.nifOrCif = nifOrCif;
        this.iban = iban;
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

    public void setNifOrCif(String nifCif) {
        this.nifOrCif = nifCif;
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
