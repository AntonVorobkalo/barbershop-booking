package com.anton.barbershop.barbershop_booking.dto.Booking;

import com.anton.barbershop.barbershop_booking.model.entity.BookingStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public class BookingResponse {
        private UUID id;
        private String barberName;
        private String customerName;
        private String customerEmail;
        private String customerPhone;
        private LocalDateTime dateTime;
        private String comment;
        private BookingStatus status;
        private LocalDateTime createdAt;

    public BookingResponse() {}

    public BookingResponse(UUID id, String barberName, String customerName, String customerEmail, String customerPhone, LocalDateTime dateTime, String comment, BookingStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.barberName = barberName;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.dateTime = dateTime;
        this.comment = comment;
        this.status = status;
        this.createdAt = createdAt;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getBarberName() {
        return barberName;
    }

    public void setBarberName(String barberName) {
        this.barberName = barberName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
