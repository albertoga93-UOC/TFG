package com.tfg.reservadeportivas.payment.entity;


import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.enums.PayState;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pay")
public class Pay {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "amount",precision = 10, scale = 2, nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "state", nullable = false)
    private PayState state;

    @Column(name = "pay_date", nullable = true)
    private LocalDateTime payDate;

    @Column(name = "creation_date", nullable = false)
    private LocalDateTime creationDate;

    @Column(name = "refunded_date", nullable = false)
    private LocalDateTime refundedDate;

    @OneToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false, unique = true, updatable = false)
    private Booking booking;

    public Pay(BigDecimal amount, PayState state, LocalDateTime refundedDate, Booking booking) {
        this.amount = amount;
        this.state = state;
        this.refundedDate = refundedDate;
        this.booking = booking;
    }

    public Pay() {
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public PayState getState() {
        return state;
    }

    public void setState(PayState state) {
        this.state = state;
    }

    public LocalDateTime getPayDate() {
        return payDate;
    }

    public void setPayDate(LocalDateTime payDate) {
        this.payDate = payDate;
    }

    public LocalDateTime getRefundedDate() {
        return refundedDate;
    }

    public void setRefundedDate(LocalDateTime refundedDate) {
        this.refundedDate = refundedDate;
    }

    public Booking getBooking() {
        return booking;
    }

    public void setBooking(Booking booking) {
        this.booking = booking;
    }

    @PrePersist
    protected void onPersist(){
        this.creationDate = LocalDateTime.now();
    }
}
