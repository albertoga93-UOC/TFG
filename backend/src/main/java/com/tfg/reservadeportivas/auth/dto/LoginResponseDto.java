package com.tfg.reservadeportivas.auth.dto;

public class LoginResponseDto {

    private String token;
    private String name;
    private String rol;

    public LoginResponseDto() {
    }

    public LoginResponseDto(String token, String name, String rol) {
        this.token = token;
        this.name = name;
        this.rol = rol;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
