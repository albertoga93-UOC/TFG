package com.tfg.reservadeportivas.facility.entity;

import com.tfg.reservadeportivas.address.entity.Address;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import com.tfg.reservadeportivas.owner.entity.Owner;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sport_facility")
public class SportFacility {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "sport_type", nullable = false)
    private SportType sportType;

    @Column(name = "ability", nullable = false)
    private int ability;

    @Column(name = "price_per_hour",precision = 10, scale = 2, nullable = false)
    private BigDecimal pricePerHour;

    @Column(name = "min_duration", nullable = false)
    private int minDuration;

    @Enumerated(EnumType.STRING)
    @Column(name = "state_facility", nullable = false)
    private StateFacility stateFacility;

    @Column(name = "registration_date", nullable = false)
    private LocalDate registrationDate;

    @Column(name = "termination_date", nullable = false)
    private LocalDate terminationDate;

    @OneToMany(mappedBy = "sportFacility")
    private List<Booking> bookings = new ArrayList<>();

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id", nullable = false, updatable = false)
    private Owner owner;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id", unique = true)
    private Address address;

    @OneToMany(mappedBy = "sportFacility", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("sortOrder ASC")
    private List<SportFacilityPhoto> sportFacilityPhotos = new ArrayList<>();

    @OneToMany(mappedBy = "sportFacility", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TimeSlot> timeSlots = new ArrayList<>();

    @OneToMany(mappedBy = "sportFacility", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BlockTimeSlot> blockTimeSlots = new ArrayList<>();

    @OneToMany(mappedBy = "sportFacility")
    private List<Assessment> assessments = new ArrayList<>();

    public SportFacility(Long id, String name, String description, SportType sportType, int ability,
                         BigDecimal pricePerHour, int minDuration, StateFacility stateFacility, LocalDate registrationDate,
                         LocalDate terminationDate,Owner owner, Address address) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.sportType = sportType;
        this.ability = ability;
        this.pricePerHour = pricePerHour;
        this.minDuration = minDuration;
        this.stateFacility = stateFacility;
        this.registrationDate = registrationDate;
        this.terminationDate = terminationDate;
        this.owner = owner;
        this.address = address;
    }

    public SportFacility() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SportType getSportType() {
        return sportType;
    }

    public void setSportType(SportType sportType) {
        this.sportType = sportType;
    }

    public int getAbility() {
        return ability;
    }

    public void setAbility(int ability) {
        this.ability = ability;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public void setPricePerHour(BigDecimal pricePerHour) {
        this.pricePerHour = pricePerHour;
    }

    public int getMinDuration() {
        return minDuration;
    }

    public void setMinDuration(int minDuration) {
        this.minDuration = minDuration;
    }

    public StateFacility getStateFacility() {
        return stateFacility;
    }

    public void setStateFacility(StateFacility stateFacility) {
        this.stateFacility = stateFacility;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDate registrationDate) {
        this.registrationDate = registrationDate;
    }

    public LocalDate getTerminationDate() {
        return terminationDate;
    }

    public void setTerminationDate(LocalDate terminationDate) {
        this.terminationDate = terminationDate;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner owner) {
        this.owner = owner;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<SportFacilityPhoto> getSportFacilityPhotos() {
        return sportFacilityPhotos;
    }

    public void setSportFacilityPhotos(List<SportFacilityPhoto> sportFacilityPhotos) {
        this.sportFacilityPhotos = sportFacilityPhotos;
    }

    public List<TimeSlot> getTimeSlots() {
        return timeSlots;
    }

    public void setTimeSlots(List<TimeSlot> timeSlots) {
        this.timeSlots = timeSlots;
    }

    public List<BlockTimeSlot> getBlockTimeSlots() {
        return blockTimeSlots;
    }

    public void setBlockTimeSlots(List<BlockTimeSlot> blockTimeSlots) {
        this.blockTimeSlots = blockTimeSlots;
    }

    public List<Assessment> getAssessments() {
        return assessments;
    }

    public void setAssessments(List<Assessment> assessments) {
        this.assessments = assessments;
    }

    @PrePersist
    protected void onPersist(){
        this.registrationDate = LocalDate.now();
    }
}
