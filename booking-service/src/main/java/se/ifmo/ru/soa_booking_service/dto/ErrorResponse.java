package se.ifmo.ru.soa_booking_service.dto;

public record ErrorResponse(String title, int status, String detail) {
}
