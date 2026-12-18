package com.dto;

public record ChargerSearchDto(String station, int chargerId, String connector, double powerKw, double pricePerKwh) {
}
