package com.tfg.reservadeportivas.user.dto;

import com.tfg.reservadeportivas.address.dto.AddressResponseDto;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.owner.dto.OwnerResponseDto;
import java.time.LocalDate;


public class UserResponseDto {

    private String email;


    private String name;

    private String lastName;

    private String phone;

    private String rol;

    private LocalDate registrationDate;

    private AddressResponseDto address;

    private OwnerResponseDto owner;

    public UserResponseDto() {
    }

    public UserResponseDto(String email, String name, String phone, String lastName, String rol,
                           LocalDate registrationDate, AddressResponseDto address, OwnerResponseDto owner) {
        this.email = email;
        this.name = name;
        this.phone = phone;
        this.lastName = lastName;
        this.rol = rol;
        this.registrationDate = registrationDate;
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

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public AddressResponseDto getAddress() {
        return address;
    }

    public void setAddress(AddressResponseDto address) {
        this.address = address;
    }

    public OwnerResponseDto getOwner() {
        return owner;
    }

    public void setOwner(OwnerResponseDto owner) {
        this.owner = owner;
    }
}
