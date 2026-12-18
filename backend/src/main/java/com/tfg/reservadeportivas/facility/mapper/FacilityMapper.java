package com.tfg.reservadeportivas.facility.mapper;

import com.tfg.reservadeportivas.address.mapper.AddressMapper;
import com.tfg.reservadeportivas.admin.dto.FacilitiesAdmindResponseDto;
import com.tfg.reservadeportivas.admin.dto.FacilityToAdminResponseDto;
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

import java.math.BigDecimal;
import java.util.List;


@Component
public class FacilityMapper {

    private final AssessmentMapper assessmentMapper;
    private final FacilityPhotoMapper facilityPhotoMapper;
    private final TimeSlotMapper timeSlotMapper;
    private final AddressMapper addressMapper;

    public FacilityMapper(AssessmentMapper assessmentMapper, FacilityPhotoMapper facilityPhotoMapper,
                          TimeSlotMapper timeSlotMapper, AddressMapper addressMapper) {
        this.assessmentMapper = assessmentMapper;
        this.facilityPhotoMapper = facilityPhotoMapper;
        this.timeSlotMapper = timeSlotMapper;
        this.addressMapper = addressMapper;
    }

    public FacilitiesResponseDto facilityToFacilitesDto(SportFacility facility, Double averageAssessment,
                                                        Long numAssessment) {

        List<SportFacilityPhotoResponseDto> photos =
                facility.getSportFacilityPhotos()
                        .stream()
                        .map(facilityPhotoMapper::sportGacilityPhotoToDto)
                        .toList();

        return new FacilitiesResponseDto(
                facility.getId(),
                facility.getName(),
                facility.getSportType().getDescription(),
                facility.getAbility(),
                averageAssessment,
                numAssessment.intValue(),
                facility.getPricePerHour(),
                facility.getMinDuration(),
                facility.getAddress().getCity(),
                photos
        );
    }

    public FacilityResponseDto facilityToFacilityDto(
            SportFacility facility,
            List<Assessment> assessments,
            Double averageAssessment,
            Long numAssessment) {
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
                facility.getId(),
                facility.getName(),
                facility.getDescription(),
                facility.getSportType().name(),
                averageAssessment,
                numAssessment.intValue(),
                facility.getAbility(),
                facility.getPricePerHour(),
                facility.getMinDuration(),
                facility.getAddress().getCity(),
                assessmentResponseDtos,
                sportFacilityPhotoResponseDtos,
                timeSlotResponseDtos,
                facility.getAddress().getLatitude(),
                facility.getAddress().getLongitude(),
                addressMapper.addressToDto(facility.getAddress()));
    }

    public FacilitiesAdmindResponseDto facilitiesToAdminToDto(SportFacility facility){
        return new FacilitiesAdmindResponseDto(
                facility.getId(),
                facility.getName(),
                facility.getAddress().getCity(),
                facility.getOwner().getBusinessName(),
                facility.getOwner().getPhone(),
                facility.getOwner().getEmail()
        );
    }

    public FacilityToAdminResponseDto facilityToAdminDto(SportFacility facility){
        return new FacilityToAdminResponseDto(
                facility.getId(),
                facility.getName(),
                facility.getDescription(),
                facility.getAddress().getCity(),
                facility.getOwner().getBusinessName(),
                facility.getOwner().getPhone(),
                facility.getOwner().getEmail(),
                facility.getSportType().name(),
                facility.getAbility(),
                facility.getPricePerHour(),
                facility.getMinDuration()
        );
    }

}



