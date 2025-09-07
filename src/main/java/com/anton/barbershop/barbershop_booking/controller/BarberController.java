package com.anton.barbershop.barbershop_booking.controller;

import com.anton.barbershop.barbershop_booking.dto.BarberDto;
import com.anton.barbershop.barbershop_booking.dto.BarberRequest;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.service.BarberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/barbers")
public class BarberController {
    private final BarberService barberService;

    public BarberController(BarberService barberService) {
        this.barberService = barberService;
    }

    @GetMapping
    public List<BarberDto> getAllBarbers() {
        return barberService.getAllBarbers();
    }

    @PostMapping
    public ResponseEntity<Barber> createBarber(@RequestBody BarberRequest request) {
        Barber barber = new Barber();
        barber.setName(request.getName());
        barber.setSpecialization(request.getSpecialization());

        Barber savedBarber = barberService.createBarber(barber);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBarber);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Barber> deleteBarber(@PathVariable("id") Long id ) {
        barberService.deleteBarber(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
