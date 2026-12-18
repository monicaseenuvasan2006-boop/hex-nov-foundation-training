package com.dto;

public record Reviewdto(
        int id,
        int rating,
        String reviewText,
        int productId
) {
}
