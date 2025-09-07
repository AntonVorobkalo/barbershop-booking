package com.anton.barbershop.barbershop_booking.mapper;

import com.anton.barbershop.barbershop_booking.dto.BarberDto;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BarberMapper {
    BarberMapper INSTANCE = Mappers.getMapper(BarberMapper.class);

    BarberDto toDto(Barber barber);
}
