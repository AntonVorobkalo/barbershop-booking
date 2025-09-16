package com.anton.barbershop.barbershop_booking.dto.Booking;

import java.time.LocalDateTime;

public class BookingRequest {
    private Long barberId;
    private String customerName;
    private String customerEmail;
    private String customerPhone;
    private LocalDateTime dateTime;
    private String comment;

    public BookingRequest() {}

    public BookingRequest(Long barberId, String customerName, String customerEmail, String customerPhone, LocalDateTime dateTime, String comment) {
        this.barberId = barberId;
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.customerPhone = customerPhone;
        this.dateTime = dateTime;
        this.comment = comment;
    }

    public Long getBarberId() {
        return barberId;
    }

    public void setBarberId(Long barberId) {
        this.barberId = barberId;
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
}
