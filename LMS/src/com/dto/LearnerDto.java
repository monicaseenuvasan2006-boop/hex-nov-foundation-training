package com.dto;
import com.dto.EnrolledCourseDto;
import java.util.List;

public record LearnerDto(
        int learnerId,
        String learnerName,
        String username,
        String email,
        String city
) { }