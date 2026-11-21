package com.tfg.reservadeportivas.facility.mapper;

import com.tfg.reservadeportivas.facility.dto.SportFacilityPhotoResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacilityPhoto;
import org.springframework.stereotype.Component;

@Component
public class FacilityPhotoMapper {

    public SportFacilityPhotoResponseDto sportGacilityPhotoToDto(SportFacilityPhoto sportFacilityPhoto){
        return new SportFacilityPhotoResponseDto(sportFacilityPhoto.getUrl(),
                sportFacilityPhoto.getSortOrder());
    }
}
