package com.tfg.reservadeportivas.enums;

public enum RoadType {
    CALLE("Calle"),
    AVENIDA("Avenida"),
    PLAZA("Plaza"),
    PASEO("Paseo"),
    CARRETERA("Carretera"),
    CAMINO("Camino"),
    URBANIZACION("Urbanización"),
    POLIGONO("Polígono");

    private final String description;

    RoadType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
