package com.anton.barbershop.barbershop_booking.dto.Booking;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public class BookingRequest {
    @NotNull(message = "Barber ID обязателен")
    private Long barberId;

    @NotBlank(message = "Имя пользователя обязательно")
    private String customerName;

    @NotBlank(message = "Почта пользователя обязательна")
    @Email(message = "Неверный email")
    private String customerEmail;

    @NotBlank(message = "Телефон обязателен")
    @Pattern(regexp = "\\+?[0-9]{10,15}", message = "Телефон должен быть в формате +71234567890")
    private String customerPhone;

    @NotNull(message = "Дата и время обязательны")
    @Future(message = "Дата и время должны быть в будущем")
    private LocalDateTime dateTime;

    @Size(max = 255, message = "Комментарий не должен превышать 255 символов")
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
