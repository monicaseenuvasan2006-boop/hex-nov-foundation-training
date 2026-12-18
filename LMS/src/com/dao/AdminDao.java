package com.dao;

import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.dto.InstructorDto;
import com.model.Instructor;
import java.util.List;

public interface AdminDao {
    List<CourseDto> getCourseInfo();
    List<LearnerDto> getLearnersInfo();
    List<InstructorDto> getInstructorsInfo();
    void instructorSignUp(Instructor instructor);
    List<CourseDto> getCourseInfoByDepartment();
    List<CourseDto> getCourseInfoWithSorting();
}