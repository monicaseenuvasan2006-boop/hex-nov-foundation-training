package com.dao.impl;

import com.dao.AdminDao;
import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.dto.InstructorDto;
import com.model.Instructor;
import com.repository.AdminRepository;
import com.utility.CourseSortUtility;
import java.util.Comparator;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class AdminDaoImpl implements AdminDao {
    AdminRepository adminRepository = new AdminRepository();

    @Override
    public List<CourseDto> getCourseInfo() {
        return adminRepository.getCourseInfo();
    }

    @Override
    public  List<LearnerDto> getLearnersInfo(){
        return adminRepository.getLearnersInfo();
    }

    @Override
    public List<InstructorDto> getInstructorsInfo() {
        return adminRepository.getInstructorsInfo();
    }

    @Override
    public void instructorSignUp(Instructor instructor) {
        adminRepository.instructorSignUp(instructor);
    }

    @Override
    public List<CourseDto> getCourseInfoByDepartment() {
        List<CourseDto> list = adminRepository.getCourseInfo();

        List<String> listDept =
                list.stream().map(c-> c.departmentName()).distinct().toList();

        int count = 1;
        for(String dept : listDept){
            IO.println("Press " + count++ + " for " + dept);
        }

        Scanner sc = new Scanner(System.in);

        IO.println("Enter your choice:");
        int choice = sc.nextInt();

        if (choice < 1 || choice > listDept.size()) {
            IO.println("Invalid choice");
            return List.of();
        }

        String selectedDept = listDept.get(choice - 1);

        List<CourseDto> filteredList = list.stream()
                .filter(c -> c.departmentName().equalsIgnoreCase(selectedDept))
                .toList();

        return filteredList;
    }

    @Override
    public List<CourseDto> getCourseInfoWithSorting() {

        List<CourseDto> list = adminRepository.getCourseInfo();

        IO.println("1 for Sorting by fee ASC");
        IO.println("2 for Sorting by fee DESC");
        IO.println("3 for Sorting by natural order of Id");
        IO.println("4 for Sorting by course name");

        Scanner sc=new Scanner(System.in);
        int input = sc.nextInt();

        switch (input) {

            case 1 -> {
                IO.println("Courses sorted by fee ASC");

                return list.stream()
                        .sorted(new CourseSortUtility())
                        .toList();
            }

            case 2 -> {
                return list.stream()
                        .sorted((c1, c2) ->
                                Double.compare(c2.fee(), c1.fee()))
                        .toList();
            }

            case 3 -> {
                return list.stream()
                        .sorted(Comparator.comparing(CourseDto::courseId))
                        .toList();
            }

            case 4 -> {
                return list.stream()
                        .sorted((c1, c2) ->
                                c1.courseName().compareToIgnoreCase(c2.courseName()))
                        .toList();
            }

            default -> {
                IO.println("Invalid input");
                return List.of();
            }
        }
    }
}