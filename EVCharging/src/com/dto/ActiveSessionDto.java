package com.dto;

public record ActiveSessionDto(int sessionId, int reservationId, String station, int chargerId, String startTime) {
}
