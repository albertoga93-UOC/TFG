package com.tfg.reservadeportivas.enums;

public enum SportType {
    PADEL("Padel"),
    TENNIS("Tenis"),
    FOOTBALL7("Futbol 7"),
    FOOTBALL11("Futbol 11"),
    FUTSAL("Futbol sala"),
    BASKETBALL("Baloncesto"),
    VOLLEYBALL("Volleyball"),
    BADMINTON("Batminton"),
    SQUASH("Squash"),
    CLIMBING("Escalada"),
    SWIMINGPOOL("Natacioó");

    private String description;

    SportType(String description) {
        this.description = description;
    }

    public String getDescription(){
        return description;
    }
}
