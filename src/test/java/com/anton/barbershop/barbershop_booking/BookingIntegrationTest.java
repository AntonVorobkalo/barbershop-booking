package com.anton.barbershop.barbershop_booking;

import com.anton.barbershop.barbershop_booking.dto.Booking.BookingRequest;
import com.anton.barbershop.barbershop_booking.dto.Booking.BookingResponse;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.repository.BarberRepository;
import com.anton.barbershop.barbershop_booking.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Testcontainers
public class BookingIntegrationTest {
    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");


    @DynamicPropertySource
    static void configure(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    private BookingService bookingService;

    @Autowired
    private BarberRepository barberRepository;

    @Test
    void shouldCreateBookingAndPersistInDb() {
        Barber barber = new Barber();
        barber.setName("Integration Barber");
        barber = barberRepository.save(barber);

        BookingRequest request = new BookingRequest();
        request.setCustomerName("Anton");
        request.setCustomerEmail("anton@example.com");
        request.setCustomerPhone("123456789");
        request.setDateTime(LocalDateTime.of(2025, 9, 25, 14, 0));
        request.setBarberId(barber.getId());

        BookingResponse response = bookingService.createBooking(request);

        assertNotNull(response.getId());
        assertEquals("Anton", response.getCustomerName());
    }
}
