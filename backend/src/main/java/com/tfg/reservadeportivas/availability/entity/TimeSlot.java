package com.tfg.reservadeportivas.availability.entity;


import com.tfg.reservadeportivas.facility.entity.SportFacility;
import jakarta.persistence.*;

import java.time.DayOfWeek;
import java.time.LocalDate;

@Entity
@Table(name = "time_slot", indexes = @Index(columnList = "sport_facility_id, week_day"))
public class TimeSlot {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "week_day", nullable = false)
    private DayOfWeek weekDay;

    @Column(name = "start_hour", nullable = false)
    private LocalDate startHour;

    @Column(name = "end_hour", nullable = false)
    private LocalDate endtHour;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sport_facility_id", nullable = false, updatable = false)
    private SportFacility sportFacility;

    public TimeSlot(Long id, DayOfWeek weekDay, LocalDate startHour, LocalDate endtHour, SportFacility sportFacility) {
        this.id = id;
        this.weekDay = weekDay;
        this.startHour = startHour;
        this.endtHour = endtHour;
        this.sportFacility = sportFacility;
    }

    public TimeSlot() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DayOfWeek getWeekDay() {
        return weekDay;
    }

    public void setWeekDay(DayOfWeek weekDay) {
        this.weekDay = weekDay;
    }

    public LocalDate getEndtHour() {
        return endtHour;
    }

    public void setEndtHour(LocalDate endtHour) {
        this.endtHour = endtHour;
    }

    public LocalDate getStartHour() {
        return startHour;
    }

    public void setStartHour(LocalDate startHour) {
        this.startHour = startHour;
    }

    public SportFacility getSportFacility() {
        return sportFacility;
    }

    public void setSportFacility(SportFacility sportFacility) {
        this.sportFacility = sportFacility;
    }
}
