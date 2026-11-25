package com.tfg.reservadeportivas.facility.mapper;

import com.tfg.reservadeportivas.assessment.dto.AssessmentResponseDto;
import com.tfg.reservadeportivas.assessment.entity.Assessment;
import com.tfg.reservadeportivas.assessment.mapper.AssessmentMapper;
import com.tfg.reservadeportivas.availability.dto.TimeSlotResponseDto;
import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import com.tfg.reservadeportivas.availability.mapper.TimeSlotMapper;
import com.tfg.reservadeportivas.facility.dto.FacilitiesResponseDto;
import com.tfg.reservadeportivas.facility.dto.FacilityResponseDto;
import com.tfg.reservadeportivas.facility.dto.SportFacilityPhotoResponseDto;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.entity.SportFacilityPhoto;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class FacilityMapper {

    private final AssessmentMapper assessmentMapper;
    private final FacilityPhotoMapper facilityPhotoMapper;
    private final TimeSlotMapper timeSlotMapper;

    public FacilityMapper(AssessmentMapper assessmentMapper, FacilityPhotoMapper facilityPhotoMapper,
                          TimeSlotMapper timeSlotMapper) {
        this.assessmentMapper = assessmentMapper;
        this.facilityPhotoMapper = facilityPhotoMapper;
        this.timeSlotMapper = timeSlotMapper;
    }

    public FacilitiesResponseDto facilityToFacilitesDto(SportFacility facility) {

        List<SportFacilityPhotoResponseDto> photos =
                facility.getSportFacilityPhotos()
                        .stream()
                        .map(facilityPhotoMapper::sportGacilityPhotoToDto)
                        .toList();

        return new FacilitiesResponseDto(
                facility.getId(),
                facility.getName(),
                facility.getDescription(),
                facility.getSportType().name(),
                facility.getAbility(),
                facility.getPricePerHour(),
                facility.getMinDuration(),
                facility.getAddress().getCity(),
                photos
        );
    }

    public FacilityResponseDto facilityToFacilityDto(SportFacility facility, List<Assessment> assessments){

        List<AssessmentResponseDto> assessmentResponseDtos = assessments
                .stream()
                .map(assessmentMapper::assessmentToDto)
                .toList();

        List<SportFacilityPhoto> sportFacilityPhotos = facility.getSportFacilityPhotos();
        List<SportFacilityPhotoResponseDto> sportFacilityPhotoResponseDtos = sportFacilityPhotos.stream()
                .map(facilityPhotoMapper::sportGacilityPhotoToDto)
                .toList();

        List<TimeSlot> timeSlots = facility.getTimeSlots();
        List<TimeSlotResponseDto> timeSlotResponseDtos = timeSlots.stream()
                .map(timeSlotMapper::timeSlotYoDto)
                .toList();

        return new FacilityResponseDto(
                facility.getName(),
                facility.getDescription(),
                facility.getSportType().name(),
                facility.getAbility(),
                facility.getPricePerHour(),
                facility.getMinDuration(),
                facility.getAddress().getCity(),
                assessmentResponseDtos,
                sportFacilityPhotoResponseDtos,
                timeSlotResponseDtos);
    }
}



