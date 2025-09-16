package com.anton.barbershop.barbershop_booking.repository;

import com.anton.barbershop.barbershop_booking.model.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
}
