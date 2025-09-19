package com.anton.barbershop.barbershop_booking.service;

import com.anton.barbershop.barbershop_booking.dto.Booking.BookingRequest;
import com.anton.barbershop.barbershop_booking.dto.Booking.BookingResponse;
import com.anton.barbershop.barbershop_booking.mapper.BookingMapper;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.model.entity.Booking;
import com.anton.barbershop.barbershop_booking.model.entity.BookingStatus;
import com.anton.barbershop.barbershop_booking.repository.BarberRepository;
import com.anton.barbershop.barbershop_booking.repository.BookingRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final BarberRepository barberRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository, BookingMapper bookingMapper, BarberRepository barberRepository) {
        this.bookingRepository = bookingRepository;
        this.bookingMapper = bookingMapper;
        this.barberRepository = barberRepository;
    }

    public BookingResponse createBooking(BookingRequest bookingRequest) {
        Barber barber = barberRepository.findById(bookingRequest.getBarberId()).orElseThrow(() -> new RuntimeException("Barber not found"));

        // 2. Проверяем рабочее время
        LocalTime time = bookingRequest.getDateTime().toLocalTime();
        if (time.isBefore(LocalTime.of(10, 0)) || time.isAfter(LocalTime.of(21, 0))) {
            throw new IllegalArgumentException("Barber works from 10:00 to 22:00");
        }

        // 3. Проверяем, что время кратно 1 часу
        if (time.getMinute() != 0) {
            throw new IllegalArgumentException("Bookings must be on the hour (10:00, 11:00, etc.)");
        }

        // 4. Проверяем, что слот свободен
        boolean exists = bookingRepository.existsByBarberIdAndDateTime(bookingRequest.getBarberId(), bookingRequest.getDateTime());
        if (exists) {
            throw new IllegalArgumentException("This time slot is already booked");
        }

        // 5. Проверяем, что дата не в прошлом
        if (bookingRequest.getDateTime().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Cannot book in the past");
        }

        Booking booking = bookingMapper.toEntity(bookingRequest, barber);

        Booking savedBooking = bookingRepository.save(booking);

        return bookingMapper.toResponse(savedBooking);
    }

    public List<BookingResponse> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(bookingMapper::toResponse)
                .collect(Collectors.toList());
    }

    public BookingResponse getBookingById(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found"));
        return bookingMapper.toResponse(booking);
    }


    public BookingResponse approveBooking(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found"));
        booking.setStatus(BookingStatus.APPROVED);
        bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }

    public BookingResponse cancelBooking(UUID id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found"));
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
        return bookingMapper.toResponse(booking);
    }
}
