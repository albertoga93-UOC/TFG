package com.tfg.reservadeportivas.booking.service;

import com.tfg.reservadeportivas.availability.entity.BlockTimeSlot;
import com.tfg.reservadeportivas.booking.dto.BookingRequestDto;
import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.booking.repository.BookingRepository;
import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.CanceledBy;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.enums.StateFacility;
import com.tfg.reservadeportivas.exception.exception.BookingException;
import com.tfg.reservadeportivas.exception.exception.SportFacilityException;
import com.tfg.reservadeportivas.exception.exception.TimeException;
import com.tfg.reservadeportivas.exception.exception.UserNotfoundException;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.facility.repository.SportFacilityRepository;
import com.tfg.reservadeportivas.user.entity.User;
import com.tfg.reservadeportivas.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDateTime;

import java.util.List;


@Service
public class BookiengService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final SportFacilityRepository sportFacilityRepository;

    public BookiengService(BookingRepository bookingRepository, UserRepository userRepository, SportFacilityRepository sportFacilityRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.sportFacilityRepository = sportFacilityRepository;
    }



    @Transactional
    public Long createBooking(Long userId, Long facilityId, BookingRequestDto dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotfoundException("Usuario no encontrado"));

        SportFacility sportFacility = sportFacilityRepository.findById(facilityId)
                .orElseThrow(() -> new SportFacilityException("Instalación no encontrada"));

        List<Booking> existingBookings = sportFacility.getBookings();
        List<BlockTimeSlot> existingBlocks = sportFacility.getBlockTimeSlots();

        if (sportFacility.getStateFacility() != StateFacility.ASSET) {
            throw new SportFacilityException("Esta instalación no está disponible para reservar");
        }

        LocalDateTime now = LocalDateTime.now();

        if (dto.getStartBooking().isBefore(now) ||
                !dto.getEndBooking().isAfter(dto.getStartBooking())) {
            throw new BookingException("Los horarios son incompatibles");
        }

        boolean matchBooking = existingBookings.stream()
                .filter(bk -> (bk.getState() == BookingState.CONFIRMED ||
                        bk.getState() == BookingState.PENDING)
                                && bk.getStartBooking().toLocalDate().equals(dto.getStartBooking().toLocalDate()))
                .anyMatch(bk ->
                        dto.getStartBooking().isBefore(bk.getEndBooking()) &&
                                dto.getEndBooking().isAfter(bk.getStartBooking())
                );

        if(matchBooking){
            throw new TimeException("La selección de su reserva no esta disponible");
        }

        boolean matchBlock = existingBlocks.stream()
                .filter(block ->
                        block.getDate().equals(dto.getStartBooking().toLocalDate())
                )
                .anyMatch(block ->
                        dto.getStartBooking().toLocalTime().isBefore(block.getEndHour()) &&
                                dto.getEndBooking().toLocalTime().isAfter(block.getStartHour())
                );

        if(matchBlock){
            throw new TimeException("La selección de su reserva no está disponible");
        }

        Booking booking = new Booking(
                dto.getStartBooking(),
                dto.getEndBooking(),
                sportFacility.getPricePerHour(),
                BookingState.PENDING,
                null,
                null,
                user,
                sportFacility);

        Booking savedBooking = bookingRepository.save(booking);

        return savedBooking.getId();
    }

    @Transactional
    @Scheduled(cron = "0 */30 * * * *")
    public void completeBookings(){

        List<Booking> bookings = bookingRepository.findByStateAndEndBookingLessThanEqual(BookingState.CONFIRMED, LocalDateTime.now());

        for(Booking booking : bookings){
            booking.setState(BookingState.COMPLETED);
        }
    }

    @Transactional
    @Scheduled(cron = "0 */10 * * * *")
    public void cancelExpiredBookings() {

        LocalDateTime limit = LocalDateTime.now().minusMinutes(15);

        List<Booking> bookings =
                bookingRepository.findByStateAndCreationDateBefore(
                        BookingState.PENDING,
                        limit
                );

        for (Booking booking : bookings) {
            booking.setState(BookingState.CANCELED);
            booking.setCanceledDate(LocalDateTime.now());
            booking.setCanceledBy(CanceledBy.SYSTEM);
        }
    }


}

