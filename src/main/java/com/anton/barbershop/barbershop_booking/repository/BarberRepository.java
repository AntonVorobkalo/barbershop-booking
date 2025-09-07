package com.anton.barbershop.barbershop_booking.repository;

import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BarberRepository extends JpaRepository<Barber, Long> {

}
