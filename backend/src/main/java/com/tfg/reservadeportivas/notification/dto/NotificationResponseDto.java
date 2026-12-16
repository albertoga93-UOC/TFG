package com.tfg.reservadeportivas.notification.dto;


import java.time.LocalDateTime;

public class NotificationResponseDto {

    private Long id;
    private String type;
    private String message;
    private String context;
    private boolean read;
    private LocalDateTime creationDate;
    private Long bookingId;

    public NotificationResponseDto(Long id, String type, String message, String context, boolean read,
                                   LocalDateTime creationDate, Long bookingId) {

        this.id = id;
        this.type = type;
        this.message = message;
        this.context = context;
        this.read = read;
        this.creationDate = creationDate;
        this.bookingId = bookingId;
    }

    public Long getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getMessage() {
        return message;
    }

    public String getContext() {
        return context;
    }

    public boolean isRead() {
        return read;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }
}
