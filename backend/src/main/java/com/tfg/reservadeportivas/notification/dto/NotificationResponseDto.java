package com.tfg.reservadeportivas.notification.dto;




public class NotificationResponseDto {

    private String type;
    private String message;
    private String context;
    private boolean read;

    public NotificationResponseDto(String type, String message, String context, boolean read) {
        this.type = type;
        this.message = message;
        this.context = context;
        this.read = read;
    }

    public NotificationResponseDto() {
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }
}
