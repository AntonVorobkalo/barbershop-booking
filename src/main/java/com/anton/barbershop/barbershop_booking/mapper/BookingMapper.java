package com.anton.barbershop.barbershop_booking.mapper;

import com.anton.barbershop.barbershop_booking.dto.Booking.BookingRequest;
import com.anton.barbershop.barbershop_booking.dto.Booking.BookingResponse;
import com.anton.barbershop.barbershop_booking.model.entity.Barber;
import com.anton.barbershop.barbershop_booking.model.entity.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BookingMapper {
    BookingMapper INSTANCE = Mappers.getMapper(BookingMapper.class);

    // Из Request → в Entity
    @Mapping(target = "id", ignore = true) // id генерится БД
    @Mapping(target = "createdAt", expression = "java(java.time.LocalDateTime.now())")
    @Mapping(target = "status", expression = "java(com.anton.barbershop.barbershop_booking.model.entity.BookingStatus.PENDING)")
    @Mapping(target = "barber", source = "barber")
    Booking toEntity(BookingRequest request, Barber barber);

    // Из Entity → в Response
    @Mapping(target = "barberName", expression = "java(booking.getBarber() != null ? booking.getBarber().getName() : null)")
    BookingResponse toResponse(Booking booking);
}
