package com.tfg.reservadeportivas.owner.service;

import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.booking.repository.BookingRepository;
import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.CanceledBy;
import com.tfg.reservadeportivas.enums.SportType;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.exception.exception.BookingException;
import com.tfg.reservadeportivas.exception.exception.OwnerException;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.messaging.event.BookingCanceledEvent;
import com.tfg.reservadeportivas.owner.dto.OwnerBookingResponseDto;
import com.tfg.reservadeportivas.owner.dto.CanceledBookingRequestDto;
import com.tfg.reservadeportivas.owner.dto.OwnerFacilitiesResponseDto;
import com.tfg.reservadeportivas.owner.entity.Owner;
import com.tfg.reservadeportivas.owner.mapper.OwnerMapper;
import com.tfg.reservadeportivas.owner.repository.OwnerRepository;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OwnerService {

    private final OwnerRepository ownerRepository;
    private final OwnerMapper ownerMapper;
    private final BookingRepository bookingRepository;
    private final ApplicationEventPublisher eventPublisher;

    public OwnerService(OwnerRepository ownerRepository, OwnerMapper ownerMapper, BookingRepository bookingRepository,
                        ApplicationEventPublisher eventPublisher) {
        this.ownerRepository = ownerRepository;
        this.ownerMapper = ownerMapper;
        this.bookingRepository = bookingRepository;
        this.eventPublisher = eventPublisher;
    }


    @Transactional(readOnly = true)
    public List<OwnerFacilitiesResponseDto> getfacilities(Long onwerId){
        Owner owner = ownerRepository.findById(onwerId).orElseThrow(() -> new OwnerException("Propietario no encontrado"));

        return owner.getSportFacilities().stream()
                .filter(fc -> fc.getStateFacility().equals(StateFacility.ASSET))
                .map(ownerMapper :: ownerFacilitiesToDto).toList();
    }

    @Transactional(readOnly = true)
    public List<OwnerBookingResponseDto> getBooking(Long owerId){
        Owner owner = ownerRepository.findById(owerId).orElseThrow(() -> new OwnerException("Propietario no encontrado"));

        List<SportFacility> facilities = owner.getSportFacilities();
        List<Booking> bookings = new ArrayList<>();

        for(SportFacility facility : facilities){
            List<Booking> facilityBooking = facility.getBookings();

           bookings.addAll(facilityBooking.stream()
                   .filter(bk -> bk.getState() == BookingState.CONFIRMED || bk.getState() == BookingState.PENDING).toList());
        }

        return bookings.stream()
                .map(ownerMapper :: ownerBookingToDto).toList();
    }

    @Transactional
    public void cancelBooking(Long ownerId, Long bookingId, CanceledBookingRequestDto dto){
        Owner owner = ownerRepository.findById(ownerId).orElseThrow(() -> new OwnerException("Propietario no encontrado"));

        Booking booking = bookingRepository.findById(bookingId).orElseThrow(() -> new BookingException("Reserva no encontrada"));

        if(!owner.getId().equals(booking.getSportFacility().getOwner().getId())){
            throw new AccessDeniedException("No tiene permiso para cancelar esta reserva");
        }

        booking.setState(BookingState.CANCELED);
        booking.setCanceledBy(CanceledBy.OWNER);
        booking.setCanceledDate(LocalDateTime.now());

        BookingCanceledEvent event = new BookingCanceledEvent(
                bookingId,
                booking.getUser().getId(),
                ownerId,
                booking.getSportFacility().getName(),
                booking.getStartBooking(),
                booking.getEndBooking(),
                LocalDateTime.now(),
                dto.getMessage().isEmpty() || dto.getMessage().isBlank() ? null : dto.getMessage(),
                CanceledBy.OWNER
        );

        eventPublisher.publishEvent(event);

    }

}
