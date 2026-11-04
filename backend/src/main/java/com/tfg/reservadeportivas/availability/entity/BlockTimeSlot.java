package com.tfg.reservadeportivas.availability.entity;


import com.tfg.reservadeportivas.facility.entity.SportFacility;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "block_time_slot")
public class BlockTimeSlot {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "start_hour", nullable = false)
    private LocalDate startHour;

    @Column(name = "end_hour", nullable = false)
    private LocalDate endtHour;

    @Column(name = "cause")
    private String cause;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sport_facility_id", nullable = false, updatable = false)
    private SportFacility sportFacility;

    public BlockTimeSlot(Long id, LocalDate date, LocalDate startHour, LocalDate endtHour, String cause, SportFacility sportFacility) {
        this.id = id;
        this.date = date;
        this.startHour = startHour;
        this.endtHour = endtHour;
        this.cause = cause;
        this.sportFacility = sportFacility;
    }

    public BlockTimeSlot() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDate getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalDate startHour) {
        this.startHour = startHour;
    }

    public LocalDate getEndtHour() {
        return endtHour;
    }

    public void setEndtHour(LocalDate endtHour) {
        this.endtHour = endtHour;
    }

    public String getCause() {
        return cause;
    }

    public void setCause(String cause) {
        this.cause = cause;
    }

    public SportFacility getSportFacility() {
        return sportFacility;
    }

    public void setSportFacility(SportFacility sportFacility) {
        this.sportFacility = sportFacility;
    }
}
