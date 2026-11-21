package com.tfg.reservadeportivas.facility.dto;

public class SportFacilityPhotoResponseDto {

    private String url;
    private int sortOrder;

    public SportFacilityPhotoResponseDto(String url, int sortOrder) {
        this.url = url;
        this.sortOrder = sortOrder;
    }

    public SportFacilityPhotoResponseDto() {
    }

    public String getUrl() {
        return url;
    }

    public int getSortOrder() {
        return sortOrder;
    }
}