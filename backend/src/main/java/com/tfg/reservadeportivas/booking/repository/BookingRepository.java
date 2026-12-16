package com.tfg.reservadeportivas.booking.repository;

import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.enums.BookingState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findBySportFacility_IdAndStartBookingLessThanAndEndBookingGreaterThanAndStateNot(
            Long id,
            LocalDateTime endOfDay,
            LocalDateTime startOfDay,
            BookingState state
    );

    List<Booking> findBySportFacilityIdAndState(
            Long sportFacilityId,
            BookingState state
    );

    List<Booking> findByStateAndEndBookingLessThanEqual(
            BookingState state,
            LocalDateTime date
    );

    List<Booking> findByStateAndCreationDateBefore(
            BookingState state,
            LocalDateTime date
    );
}
