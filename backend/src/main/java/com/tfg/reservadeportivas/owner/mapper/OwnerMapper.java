package com.tfg.reservadeportivas.owner.mapper;

import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.owner.dto.OwnerBookingResponseDto;
import com.tfg.reservadeportivas.owner.dto.OwnerFacilitiesResponseDto;
import com.tfg.reservadeportivas.owner.dto.OwnerResponseDto;
import com.tfg.reservadeportivas.owner.entity.Owner;
import org.springframework.stereotype.Component;

@Component
public class OwnerMapper {

    public OwnerResponseDto ownerToDto(Owner owner){
        return new OwnerResponseDto(
                owner.getOwnerType().getDescription(),
                owner.getNifOrCif(),
                owner.getBusinessName(),
                owner.getPhone(),
                owner.getEmail(),
                owner.getNameIban()
        );
    }

    public OwnerFacilitiesResponseDto ownerFacilitiesToDto(SportFacility sportFacility){
        return new OwnerFacilitiesResponseDto(
                sportFacility.getId(),
                sportFacility.getName(),
                sportFacility.getSportType().name(),
                sportFacility.getAddress().getCity(),
                sportFacility.getSportFacilityPhotos().isEmpty() ? null : sportFacility.getSportFacilityPhotos().getFirst().getUrl());
    }

    public OwnerBookingResponseDto ownerBookingToDto(Booking booking){
        return new OwnerBookingResponseDto(
                booking.getId(),
                booking.getStartBooking().toLocalDate(),
                booking.getStartBooking().toLocalTime(),
                booking.getEndBooking().toLocalTime(),
                booking.getState().name(),
                booking.getUser().getName() + " " + booking.getUser().getLastName(),
                booking.getUser().getEmail(),
                booking.getSportFacility().getName()
        );
    }
}
