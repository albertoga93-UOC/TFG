package com.tfg.reservadeportivas.enums;

public enum OwneType {
    COMPANY("Empresa"),
    PARTICULAR("Particular");

    private String description;

    OwneType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
