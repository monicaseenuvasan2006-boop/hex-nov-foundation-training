package com.dto;

public record EnrolledCourseDto(
        int learnerId,
        String learnerName,
        int courseId,
        String courseName,
        double fee,
        String instructorName,
        String departmentName
) {}
