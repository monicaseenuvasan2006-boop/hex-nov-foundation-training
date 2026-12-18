package com.controller;

import com.dao.LearnerDao;
import com.dao.impl.LearnerDaoImpl;
import com.dto.CourseDto;
import com.dto.EnrolledCourseDto;
import com.dto.CourseInstructorStatDto;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class LearnerController {
    Scanner sc = new Scanner(System.in);
    LearnerDao learnerDao = new LearnerDaoImpl();

    public void process(String username) {
        while(true){
            IO.println("--------------Learner Dashboard-----------");
            IO.println("1 to see all enrolled courses");
            IO.println("2 to enroll in a course");
            IO.println("3. View Courses by Instructor");
            IO.println("4. View Courses & Instructor Stat");
            IO.println("5. Update my details");
            IO.println("6. Delete an enrolled course");
            IO.println("0. Exit");
            IO.println("------------------------------------------");
            int input = sc.nextInt();
            if(input == 0) break;

            switch(input){
                case 1->{
                    int learnerId = learnerDao.getLearnerId(username);
                    List<EnrolledCourseDto> list =
                            learnerDao.viewEnrolledCourses(learnerId);
                    if (list.isEmpty()) {
                        System.out.println("No enrolled courses found.");
                    } else {
                        list.forEach(System.out::println);
                    }                }
                case 2->{
                    int learnerId = learnerDao.getLearnerId(username);
                    IO.println("Enter course id:");
                    int courseId = sc.nextInt();
                    IO.println("Enter amount paid:");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    IO.println("Enter coupon (Enter to skip):");
                    String coupon = sc.nextLine();
                    IO.println(learnerDao.enrollCourse(learnerId, courseId, amount, coupon));
                }
                case 3->{
                    Map<String, List<CourseDto>> map = learnerDao.viewCoursesByInstructorV1();
                    for(String key :map.keySet()){ // key is instructor_name
                        IO.println("Instructor: " + key.toUpperCase());
                        List<CourseDto> list = map.get(key);
                        IO.println("--courses taught by instructor " + key);
                        list.forEach(System.out :: println);
                    }
                }
                case 4->{
                    List<CourseInstructorStatDto> listDto = learnerDao.viewCoursesByInstructorV2();
                    listDto.forEach(System.out :: println);
                }
                case 5->{
                    int learnerId = learnerDao.getLearnerId(username);
                    sc.nextLine();                       // clear leftover newline
                    IO.println("Enter name:");
                    String name = sc.nextLine();
                    IO.println("Enter email:");
                    String email = sc.nextLine();
                    IO.println("Enter phone:");
                    String phone = sc.nextLine();
                    IO.println("Enter city:");
                    String city = sc.nextLine();
                    IO.println(learnerDao.updateLearnerDetails(learnerId, name, email, phone, city));
                }
                case 6->{
                    int learnerId = learnerDao.getLearnerId(username);
                    IO.println("Enter course id to remove:");
                    int courseId = sc.nextInt();
                    IO.println(learnerDao.deleteEnrolledCourse(learnerId, courseId));
                }
                default->{IO.println("Invalid input");}
            }
        }


    }
}