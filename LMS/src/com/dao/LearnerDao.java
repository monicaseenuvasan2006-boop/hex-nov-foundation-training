package com.dao;

import com.dto.CourseDto;
import com.dto.CourseInstructorStatDto;
import com.dto.EnrolledCourseDto;

import java.util.List;
import java.util.Map;

public interface LearnerDao {
    Map<String, List<CourseDto>> viewCoursesByInstructorV1();

    int getLearnerId(String username);

    List<EnrolledCourseDto> viewEnrolledCourses(int learnerId);
    List<CourseInstructorStatDto> viewCoursesByInstructorV2();
    String enrollCourse(int learnerId, int courseId, double amountPaid, String coupon);

    String updateLearnerDetails(int learnerId, String name, String email, String phone, String city);
    String deleteEnrolledCourse(int learnerId, int courseId);
}
