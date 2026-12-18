package com.dto;

public record ChargerDetailDto(int chargerId, String connector, double powerKw, double pricePerKwh, String status) {
}
