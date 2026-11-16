package com.tfg.reservadeportivas.enums;

public enum NotificationContext {
    OWNER("owner"),
    CLIENT("client");

    private String description;

    NotificationContext(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
