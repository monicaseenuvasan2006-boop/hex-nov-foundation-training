package com.dto;

public record InvoiceDto(int invoiceId, String invoiceDate, String station, double energyKwh,
                         double amount, double tax, double total, String paymentStatus) {
}
