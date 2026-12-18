package com.dto;

public record ReservationDto(int reservationId, String station, int chargerId, String regNumber,
                             String startTime, String endTime, String status) {
}
