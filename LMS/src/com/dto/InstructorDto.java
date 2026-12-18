package com.dto;

public record InstructorDto(
        int instructorId,
        String instructorName,
        double salary,
        String username,
        String email,
        String city
) { }
