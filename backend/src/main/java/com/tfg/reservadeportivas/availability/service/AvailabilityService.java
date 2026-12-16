package com.tfg.reservadeportivas.availability.service;

import com.tfg.reservadeportivas.availability.dto.AvailabilityResponseDto;
import com.tfg.reservadeportivas.availability.dto.AvailableSlotDto;
import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import com.tfg.reservadeportivas.availability.entity.TimeSlot;
import com.tfg.reservadeportivas.availability.repository.BlockTimeSlotRepository;
import com.tfg.reservadeportivas.availability.repository.TimeSlotRepository;
import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.booking.repository.BookingRepository;
import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.exception.exception.SportFacilityException;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class AvailabilityService {

    private final TimeSlotRepository timeSlotRepository;
    private final BlockTimeSlotRepository blockTimeSlotRepository;
    private final BookingRepository bookingRepository;
    private final SportFacilityRepository sportFacilityRepository;

    public AvailabilityService(TimeSlotRepository timeSlotRepository, BlockTimeSlotRepository blockTimeSlotRepository,
                               BookingRepository bookingRepository, SportFacilityRepository sportFacilityRepository) {
        this.timeSlotRepository = timeSlotRepository;
        this.blockTimeSlotRepository = blockTimeSlotRepository;
        this.bookingRepository = bookingRepository;
        this.sportFacilityRepository = sportFacilityRepository;
    }


    @Transactional(readOnly = true)
    public AvailabilityResponseDto getAvailability(Long facilityId, LocalDate date) {

        if (date.isBefore(LocalDate.now())) {
            return new AvailabilityResponseDto(date, List.of());
        }

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no disponible"));

        int minDuration = sportFacility.getMinDuration();

        DayOfWeek day = date.getDayOfWeek();

        List<TimeSlot> timeSlots =
                timeSlotRepository.findBySportFacility_IdAndWeekDay(facilityId, day);

        List<AvailableSlotDto> availableSlot = new ArrayList<>();

        for (TimeSlot tm : timeSlots) {

            LocalTime currentStart = tm.getStartHour();
            LocalTime currentEnd = currentStart.plusMinutes(minDuration);

            while (!currentEnd.isAfter(tm.getEndHour())
                    && currentStart.isBefore(tm.getEndHour())) {

                AvailableSlotDto addAvailableSlot =
                        new AvailableSlotDto(currentStart, currentEnd);

                availableSlot.add(addAvailableSlot);

                currentStart = currentEnd;
                currentEnd = currentEnd.plusMinutes(minDuration);
            }
        }

        List<BlockTimeSlot> blockTimeSlots =
                blockTimeSlotRepository.findBySportFacility_IdAndDate(facilityId, date);

        LocalDateTime startOfDay = date.atStartOfDay();
        LocalDateTime endOfDay = date.plusDays(1).atStartOfDay();

        List<Booking> bookings = bookingRepository
                .findBySportFacility_IdAndStartBookingLessThanAndEndBookingGreaterThanAndStateNot(
                        facilityId,
                        endOfDay,
                        startOfDay,
                        BookingState.CANCELED
                );

        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        availableSlot = availableSlot.stream()

                .filter(slot -> date.isAfter(today)
                        || (date.isEqual(today) && slot.getStarHour().isAfter(now)))

                .filter(slot -> blockTimeSlots.stream()
                        .noneMatch(block ->
                                slot.getStarHour().isBefore(block.getEndHour())
                                        && slot.getEndHour().isAfter(block.getStartHour())))

                .filter(slot -> bookings.stream()
                        .noneMatch(booking ->
                                date.atTime(slot.getStarHour()).isBefore(booking.getEndBooking())
                                        && date.atTime(slot.getEndHour()).isAfter(booking.getStartBooking())))

                .toList();

        return new AvailabilityResponseDto(date, availableSlot);
    }


}
