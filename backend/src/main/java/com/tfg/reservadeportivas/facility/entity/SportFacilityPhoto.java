package com.tfg.reservadeportivas.facility.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "sport_facility_photo")
public class SportFacilityPhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Column(name = "url", nullable = false)
    private String url;

    @Column(name = "sort_order", nullable = false)
    private int sortOrder;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "sport_facility_id", nullable = false, updatable = false)
    private SportFacility sportFacility;

    public SportFacilityPhoto(Long id, String url, int sortOrder, SportFacility sportFacility) {
        this.id = id;
        this.url = url;
        this.sortOrder = sortOrder;
        this.sportFacility = sportFacility;
    }

    public SportFacilityPhoto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }

    public SportFacility getSportFacility() {
        return sportFacility;
    }

    public void setSportFacility(SportFacility sportFacility) {
        this.sportFacility = sportFacility;
    }
}
