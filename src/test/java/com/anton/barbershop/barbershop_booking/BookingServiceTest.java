package com.anton.barbershop.barbershop_booking;

import com.anton.barbershop.barbershop_booking.dto.Booking.BookingRequest;
import com.anton.barbershop.barbershop_booking.dto.Booking.BookingResponse;
import com.anton.barbershop.barbershop_booking.mapper.BookingMapper;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.model.entity.Booking;
import com.anton.barbershop.barbershop_booking.model.entity.BookingStatus;
import com.anton.barbershop.barbershop_booking.repository.BarberRepository;
import com.anton.barbershop.barbershop_booking.repository.BookingRepository;
import com.anton.barbershop.barbershop_booking.service.BookingService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@ExtendWith(MockitoExtension.class)
public class BookingServiceTest {
    @Mock
    private BookingRepository bookingRepository;

    private BookingMapper bookingMapper = Mappers.getMapper(BookingMapper.class);

    @InjectMocks
    private BookingService bookingService;

    @Mock
    private BarberRepository barberRepository;

    @BeforeEach
    void setup() {
        // вручную прокинем маппер в сервис
        bookingService = new BookingService(bookingRepository, bookingMapper, barberRepository);
    }

    @Test
    void createBooking_shouldSaveBooking_whenSlotIsFree() {
        //given
        BookingRequest request = new BookingRequest();
        request.setCustomerName("Anton");
        request.setCustomerEmail("anton@example.com");
        request.setCustomerPhone("123456789");
        request.setDateTime(LocalDateTime.of(2025, 9, 24, 14, 0));
        request.setBarberId(1L);

        Barber barber = new Barber();
        barber.setId(1L);
        barber.setName("Barber 1");

        when(barberRepository.findById(1L)).thenReturn(Optional.of(barber));
        when(bookingRepository.existsByBarberIdAndDateTime(1L, request.getDateTime()))
                .thenReturn(false);
        when(bookingRepository.save(any(Booking.class))).thenAnswer(inv -> inv.getArgument(0));


        // when
        BookingResponse response = bookingService.createBooking(request);

        // then
        assertNotNull(response);
        assertEquals("Anton", response.getCustomerName());
        assertEquals(BookingStatus.PENDING, response.getStatus());

        verify(bookingRepository).save(any(Booking.class));
    }
}
