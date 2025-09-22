package com.anton.barbershop.barbershop_booking;

import com.anton.barbershop.barbershop_booking.dto.Booking.BookingRequest;
import com.anton.barbershop.barbershop_booking.dto.Booking.BookingResponse;
import com.anton.barbershop.barbershop_booking.mapper.BookingMapper;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.model.entity.Booking;
import com.anton.barbershop.barbershop_booking.model.entity.BookingStatus;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BookingMapperTest {
    private BookingMapper mapper = Mappers.getMapper(BookingMapper.class);

    @Test
    void shouldMapRequestToEntity() {
        Barber barber = new Barber();
        barber.setId(1L);
        barber.setName("Barber 1");

        BookingRequest request = new BookingRequest();
        request.setCustomerName("Anton");
        request.setCustomerEmail("anton@example.com");
        request.setCustomerPhone("123456789");
        request.setDateTime(LocalDateTime.of(2025, 9, 28, 14, 0));
        request.setBarberId(1L);

        Booking entity = mapper.toEntity(request, barber);

        assertEquals("Anton", entity.getCustomerName());
        assertEquals(barber, entity.getBarber());
    }


    @Test
    void shouldMapEntityToResponse() {
        Barber barber = new Barber();
        barber.setId(1L);
        barber.setName("Barber 1");

        Booking booking = new Booking();
        booking.setId(UUID.randomUUID());
        booking.setCustomerName("Anton");
        booking.setCustomerEmail("anton@example.com");
        booking.setCustomerPhone("123456789");
        booking.setDateTime(LocalDateTime.of(2025, 9, 20, 14, 0));
        booking.setBarber(barber);
        booking.setStatus(BookingStatus.PENDING);

        BookingResponse response = mapper.toResponse(booking);

        assertEquals("Anton", response.getCustomerName());
        assertEquals("Barber 1", response.getBarberName());
    }
}
