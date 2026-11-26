package com.tfg.reservadeportivas.payment.service;


import com.tfg.reservadeportivas.booking.entity.Booking;
import com.tfg.reservadeportivas.booking.repository.BookingRepository;
import com.tfg.reservadeportivas.enums.BookingState;
import com.tfg.reservadeportivas.enums.PayState;
import com.tfg.reservadeportivas.exception.exception.BookingException;
import com.tfg.reservadeportivas.exception.exception.PayException;
import com.tfg.reservadeportivas.messaging.event.BookingConfirmedEvent;
import com.tfg.reservadeportivas.payment.dto.PaymentRequestDto;
import com.tfg.reservadeportivas.payment.dto.PaymentResponseDto;
import com.tfg.reservadeportivas.payment.entity.Pay;
import com.tfg.reservadeportivas.payment.repository.PayRepository;
import com.tfg.reservadeportivas.user.entity.User;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.YearMonth;

@Service
public class PayService {

    private final PayRepository payRepository;
    private final BookingRepository bookingRepository;
    private final ApplicationEventPublisher eventPublisher;

    public PayService(PayRepository payRepository, BookingRepository bookingRepository, ApplicationEventPublisher eventPublisher) {
        this.payRepository = payRepository;
        this.bookingRepository = bookingRepository;
        this.eventPublisher = eventPublisher;
    }


    @Transactional
    public PaymentResponseDto payBooking(Long userId, Long bookingId, PaymentRequestDto dto) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingException("Reserva no encontrada"));

        User user = booking.getUser();

        if (user == null || !user.getId().equals(userId)) {
            throw new AccessDeniedException("No tienes permiso para pagar esta reserva");
        }

        if (booking.getState() != BookingState.PENDING) {
            throw new BookingException("La reserva no se puede pagar");
        }

        YearMonth expiration = YearMonth.from(dto.getExpirationDate());
        YearMonth current = YearMonth.now();

        if (expiration.isBefore(current)) {
            throw new PayException("La tarjeta está caducada");
        }

        Pay pay;
        if (booking.getPay() == null) {
            pay = new Pay();
            pay.setBooking(booking);
        } else {
            pay = booking.getPay();
        }

        pay.setAmount(booking.getPrice());

        boolean paymentSuccess = !dto.getCardNumber().equals("0000000000000000");

        if (paymentSuccess) {
            pay.setState(PayState.COMPLETED);
            pay.setPayDate(LocalDateTime.now());

            booking.setState(BookingState.CONFIRMED);



        } else {
            pay.setState(PayState.FAILED);
            pay.setPayDate(null);
        }

        payRepository.save(pay);

        if (paymentSuccess) {
            pay.setState(PayState.COMPLETED);
            pay.setPayDate(LocalDateTime.now());

            booking.setState(BookingState.CONFIRMED);

        } else {
            pay.setState(PayState.FAILED);
            pay.setPayDate(null);
        }

        payRepository.save(pay);

        if (paymentSuccess) {
            BookingConfirmedEvent event = new BookingConfirmedEvent(
                    booking.getId(),
                    booking.getUser().getId(),
                    booking.getSportFacility().getOwner().getUser().getId(),
                    booking.getSportFacility().getName(),
                    booking.getStartBooking(),
                    booking.getEndBooking(),
                    LocalDateTime.now()
            );

            eventPublisher.publishEvent(event);
        }

        PaymentResponseDto response = new PaymentResponseDto();
        response.setBookingDate(booking.getStartBooking().toLocalDate());
        response.setStartHour(booking.getStartBooking().toLocalTime());
        response.setEndHour(booking.getEndBooking().toLocalTime());
        response.setBookingState(booking.getState());
        response.setFacilityName(booking.getSportFacility().getName());
        response.setAmount(pay.getAmount());
        response.setPayState(pay.getState());
        response.setPayDate(pay.getPayDate());

        return response;


    }

}
