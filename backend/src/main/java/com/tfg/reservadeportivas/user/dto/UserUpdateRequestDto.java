package com.tfg.reservadeportivas.user.dto;

import com.tfg.reservadeportivas.address.dto.AddressUpdateRequestDto;
import com.tfg.reservadeportivas.owner.dto.OwnerUpdateRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public class UserUpdateRequestDto {
    @Email(message = "El formato del email no es válido")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "El email no tiene un formato válido")
    private String email;

    private String name;

    private String lastName;

    @Pattern(regexp = "^\\+?[0-9]{9,15}$",
            message = "El teléfono no tiene un formato válido")
    private String phone;

    @Valid
    private AddressUpdateRequestDto address;
    @Valid
    private OwnerUpdateRequestDto owner;

    public UserUpdateRequestDto() {
    }

    public UserUpdateRequestDto(String email, String name, String phone, String lastname, AddressUpdateRequestDto address, OwnerUpdateRequestDto owner) {
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.lastName = lastname;
        this.address = address;
        this.owner = owner;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastname() {
        return lastName;
    }

    public void setLastname(String lastname) {
        this.lastName = lastname;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public AddressUpdateRequestDto getAddress() {
        return address;
    }

    public void setAddress(AddressUpdateRequestDto address) {
        this.address = address;
    }

    public OwnerUpdateRequestDto getOwner() {
        return owner;
    }

    public void setOwner(OwnerUpdateRequestDto owner) {
        this.owner = owner;
    }
}
