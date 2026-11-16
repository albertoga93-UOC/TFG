package com.tfg.reservadeportivas.user.dto;

import com.tfg.reservadeportivas.address.dto.AddressRequestDto;
import com.tfg.reservadeportivas.owner.dto.OwnerRequestDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

public class UserRequestDto {

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El formato del email no es válido")
    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
            message = "El email no tiene un formato válido")
    private String email;

    @NotBlank(message = "La contraseña no puede estar vacía")
    @Size(min = 8, message = "La contraseña debe tener como mínimo 8 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$",
            message = "La contraseña debe contener al menos un caracter especial, un numero y una letra mayúscula")
    private String password;

    @NotBlank
    private String validPassword;

    @NotBlank(message = "El nombre es obligatorio")
    private String name;

    @NotBlank(message = "El apellido es obligatorio")
    private String lastName;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^\\+?[0-9]{9,15}$",
            message = "El teléfono no tiene un formato válido")
    private String phone;

    @NotNull(message = "La dirección es obligatoria")
    @Valid
    private AddressRequestDto address;

    @Valid
    private OwnerRequestDto owner;

    public UserRequestDto(String email, String password, String validPassword, String name, String lastName, String phone,
                          AddressRequestDto address, OwnerRequestDto owner) {
        this.email = email;
        this.password = password;
        this.validPassword = validPassword;
        this.name = name;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
        this.owner = owner;
    }

    public UserRequestDto() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getValidPassword() {
        return validPassword;
    }

    public void setValidPassword(String validPassword) {
        this.validPassword = validPassword;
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

    public AddressRequestDto getAddress() {
        return address;
    }

    public void setAddress(AddressRequestDto address) {
        this.address = address;
    }

    public OwnerRequestDto getOwner() {
        return owner;
    }

    public void setOwner(OwnerRequestDto owner) {
        this.owner = owner;
    }
}
