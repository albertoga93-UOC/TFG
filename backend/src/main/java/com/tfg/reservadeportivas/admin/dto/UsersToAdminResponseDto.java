package com.tfg.reservadeportivas.admin.dto;


public class UsersToAdminResponseDto {

    private Long id;

    private String name;

    private String lastName;

    private String rol;

    private String userState;

    public UsersToAdminResponseDto(Long id, String name, String lastName, String rol, String userState) {
        this.id = id;
        this.name = name;
        this.lastName = lastName;
        this.rol = rol;
        this.userState = userState;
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

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUserState() {
        return userState;
    }

    public void setUserState(String userState) {
        this.userState = userState;
    }
}
