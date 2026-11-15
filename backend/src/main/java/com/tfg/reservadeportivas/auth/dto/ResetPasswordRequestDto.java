package com.tfg.reservadeportivas.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class ResetPasswordRequestDto {

    @NotBlank
    private String token;

    @NotBlank(message = "La contraseña no puede estar vacía")
    @Size(min = 8, message = "La contraseña debe tener como mínimo 8 caracteres")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).+$",
            message = "La contraseña debe contener al menos un caracter especial, un numero y una letra mayúscula")
    private String password;

    @NotBlank
    private String validPassword;

    public ResetPasswordRequestDto() {
    }

    public ResetPasswordRequestDto(String token, String password, String validPassword) {
        this.token = token;
        this.password = password;
        this.validPassword = validPassword;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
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
}
