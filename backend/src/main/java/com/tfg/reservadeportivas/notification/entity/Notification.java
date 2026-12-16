package com.tfg.reservadeportivas.notification.entity;


import com.tfg.reservadeportivas.enums.NotificationType;
import com.tfg.reservadeportivas.enums.NotificationContext;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "booking_id")
    private Long bookingId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private NotificationType type;

    @Column(name = "message", nullable = true)
    private String message;

    @Column(name = "read", nullable = false)
    private boolean read;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Enumerated(EnumType.STRING)
    private NotificationContext notificationContext;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Notification(NotificationType type, String message, boolean read, User user, NotificationContext notificationContext,
                        Long bookingId) {

        this.type = type;
        this.message = message;
        this.read = read;
        this.user = user;
        this.notificationContext = notificationContext;
        this.bookingId = bookingId;
    }

    public Notification() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public NotificationType getType() {
        return type;
    }

    public void setType(NotificationType type) {
        this.type = type;
    }

    public String getMessagge() {
        return message;
    }

    public void setMessagge(String messagge) {
        this.message = messagge;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public NotificationContext getNotificationContext() {
        return notificationContext;
    }

    public void setNotificationContext(NotificationContext notificationContext) {
        this.notificationContext = notificationContext;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    @PrePersist
    protected void onPersist(){
        this.creationDate = LocalDateTime.now();
    }

}
