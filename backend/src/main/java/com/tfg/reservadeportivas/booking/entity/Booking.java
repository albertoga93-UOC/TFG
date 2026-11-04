package com.tfg.reservadeportivas.booking.entity;


import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "booking", indexes = @Index(columnList = "sport_facility_id, start_booking"))
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "start_booking", nullable = false)
    private LocalDateTime startBooking;

    @Column(name = "end_booking", nullable = false)
    private LocalDateTime endBooking;

    @Column(name = "price",precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "total_price",precision = 10, scale = 2, nullable = false)
    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private BookingState state;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "canceled_by")
    private Rol canceledBy;

    @Column(name = "canceled_date")
    private LocalDateTime canceledDate;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sport_facility_id", nullable = false, updatable = false)
    private SportFacility sportFacility;


    public Booking(Long id, LocalDateTime startBooking, LocalDateTime endBooking, BigDecimal price, BigDecimal totalPrice,
                   BookingState state, LocalDateTime creationDate, Rol canceledBy, LocalDateTime canceledDate, User user,
                   SportFacility sportFacility) {
        this.id = id;
        this.startBooking = startBooking;
        this.endBooking = endBooking;
        this.price = price;
        this.totalPrice = totalPrice;
        this.state = state;
        this.creationDate = creationDate;
        this.canceledBy = canceledBy;
        this.canceledDate = canceledDate;
        this.user = user;
        this.sportFacility = sportFacility;
    }

    public Booking() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getStartBooking() {
        return startBooking;
    }

    public void setStartBooking(LocalDateTime startBooking) {
        this.startBooking = startBooking;
    }

    public LocalDateTime getEndBooking() {
        return endBooking;
    }

    public void setEndBooking(LocalDateTime endBooking) {
        this.endBooking = endBooking;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public BookingState getState() {
        return state;
    }

    public void setState(BookingState state) {
        this.state = state;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public Rol getCanceledBy() {
        return canceledBy;
    }

    public void setCanceledBy(Rol canceledBy) {
        this.canceledBy = canceledBy;
    }

    public LocalDateTime getCanceledDate() {
        return canceledDate;
    }

    public void setCanceledDate(LocalDateTime canceledDate) {
        this.canceledDate = canceledDate;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public SportFacility getSportFacility() {
        return sportFacility;
    }

    public void setSportFacility(SportFacility sportFacility) {
        this.sportFacility = sportFacility;
    }

    @PrePersist
    protected void onPersist(){
        this.creationDate = LocalDateTime.now();
    }
}
