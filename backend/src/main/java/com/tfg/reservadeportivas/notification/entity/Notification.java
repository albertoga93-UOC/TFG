package com.tfg.reservadeportivas.notification.entity;


import com.tfg.reservadeportivas.enums.NotificationType;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private NotificationType type;

    @Column(name = "message", nullable = true)
    private String message;

    @Column(name = "read", nullable = false)
    private boolean read;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    public Notification(Long id, NotificationType type, String message, boolean read, LocalDateTime creationDate, User user) {
        this.id = id;
        this.type = type;
        this.message = message;
        this.read = read;
        this.creationDate = creationDate;
        this.user = user;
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

    public boolean isCheck() {
        return read;
    }

    public void setCheck(boolean check) {
        this.read = check;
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

    @PrePersist
    protected void onPersist(){
        this.creationDate = LocalDateTime.now();
    }

}
