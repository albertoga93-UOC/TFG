package com.tfg.reservadeportivas.booking.entity;


import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.CanceledBy;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.payment.entity.Pay;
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

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private BookingState state;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "canceled_by")
    private CanceledBy canceledBy;

    @Column(name = "canceled_date")
    private LocalDateTime canceledDate;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sport_facility_id", nullable = false, updatable = false)
    private SportFacility sportFacility;

    @OneToOne(fetch = FetchType.LAZY, mappedBy = "booking")
    private Pay pay;



    public Booking(LocalDateTime startBooking, LocalDateTime endBooking, BigDecimal price, BookingState state,
                   CanceledBy canceledBy, LocalDateTime canceledDate, User user, SportFacility sportFacility) {
        this.startBooking = startBooking;
        this.endBooking = endBooking;
        this.price = price;
        this.state = state;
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

    public CanceledBy getCanceledBy() {
        return canceledBy;
    }

    public void setCanceledBy(CanceledBy canceledBy) {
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

    public Pay getPay() {
        return pay;
    }

    public void setPay(Pay pay) {
        this.pay = pay;
    }

    @PrePersist
    protected void onPersist(){
        this.creationDate = LocalDateTime.now();
    }
}
