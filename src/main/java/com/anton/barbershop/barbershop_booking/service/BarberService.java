package com.anton.barbershop.barbershop_booking.service;

import com.anton.barbershop.barbershop_booking.dto.BarberDto;
import com.anton.barbershop.barbershop_booking.mapper.BarberMapper;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.repository.BarberRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarberService {
    private final BarberRepository barberRepository;
    private final BarberMapper barberMapper;

    public BarberService(BarberRepository barberRepository, BarberMapper barberMapper) {
        this.barberRepository = barberRepository;
        this.barberMapper = barberMapper;
    }

    public List<BarberDto> getAllBarbers() {
        return barberRepository.findAll().stream().map(barberMapper::toDto).toList();
    }

    public Barber createBarber(Barber barber) {
        return barberRepository.save(barber);
    }

    public void deleteBarber(Long id) {
        Barber barberForDelete = barberRepository.findById(id).orElse(null);
        barberRepository.delete(barberForDelete);
    }
}
