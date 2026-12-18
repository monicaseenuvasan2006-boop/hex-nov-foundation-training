package com.dao.impl;

import com.dao.LearnerDao;
import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;
import com.repository.AdminRepository;
import com.repository.LearnerRepository;
import com.dto.CourseInstructorStatDto;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LearnerDaoImpl implements LearnerDao {
    AdminRepository adminRepository = new AdminRepository();
    LearnerRepository learnerRepository=new LearnerRepository();
    @Override
    public Map<String, List<CourseDto>> viewCoursesByInstructorV1() {
        List<CourseDto> listCourses = adminRepository.getCourseInfo();

        return listCourses.stream()
                .collect(Collectors.groupingBy(CourseDto::instructorName));
    }

    @Override
    public int getLearnerId(String username) {
        return learnerRepository.getLearnerId(username);
    }

    @Override
    public List<EnrolledCourseDto> viewEnrolledCourses(int userId) {

        List<EnrolledCourseDto> list =
                learnerRepository.getEnrolledCourses(userId);

        return list.stream().toList();

    }

    @Override
    public List<CourseInstructorStatDto> viewCoursesByInstructorV2() { // group by using SQL
        List<CourseInstructorStatDto> list =  adminRepository.getCourseInstructorStat();
        return list;
    }

    @Override
    public String enrollCourse(int learnerId, int courseId, double amountPaid, String coupon) {
        return learnerRepository.enrollCourse(learnerId, courseId, amountPaid, coupon);
    }

    @Override
    public String updateLearnerDetails(int learnerId, String name, String email, String phone, String city) {
        return learnerRepository.updateLearnerDetails(learnerId, name, email, phone, city) > 0
                ? "Details updated successfully." : "Update failed.";
    }

    @Override
    public String deleteEnrolledCourse(int learnerId, int courseId) {
        return learnerRepository.deleteEnrolledCourse(learnerId, courseId) > 0
                ? "Enrolled course removed successfully." : "You are not enrolled in that course.";
    }
}