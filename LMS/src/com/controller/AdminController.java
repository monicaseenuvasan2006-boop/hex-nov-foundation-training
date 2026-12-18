package com.controller;

import com.dao.AdminDao;
import com.dto.LearnerDto;
import com.dto.InstructorDto;
import com.dao.impl.AdminDaoImpl;
import com.dto.CourseDto;
import com.enums.Role;
import com.model.Address;
import com.model.Contact;
import com.model.Instructor;
import com.model.User;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    Scanner sc = new Scanner(System.in);
    AdminDao adminDao = new AdminDaoImpl();

    public void displayMenu(){
        IO.println("----------ADMIN------------");
        IO.println("1 to onboard instructor"); //-- u guys do it
        IO.println("2 to view course info");
        IO.println("3 to view learner info");
        IO.println("4 to view instructor info");
        IO.println("5.to view course by department");
        IO.println("6 to view course info with sorting options");
        IO.println("0 to Exit");
        IO.println("---------------------------");
    }

    public void instructorSignUp() {

        IO.println("Enter instructor name: ");
        String name = sc.nextLine();

        IO.println("Enter username: ");
        String username = sc.nextLine();

        IO.println("Enter password: ");
        String password = sc.nextLine();

        IO.println("Enter salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        IO.println("Enter primary contact: ");
        String phone = sc.nextLine();

        IO.println("Enter main email: ");
        String email = sc.nextLine();

        IO.println("Enter city: ");
        String city = sc.nextLine();

        IO.println("Enter state: ");
        String state = sc.nextLine();

        IO.println("Enter pincode: ");
        String pincode = sc.nextLine();

        User user = new User(username, password, Role.INSTRUCTOR, true);

        Contact contact = new Contact();
        contact.setPrimaryContact(phone);
        contact.setPrimaryEmail(email);

        Address address = new Address();
        address.setCity(city);
        address.setState(state);
        address.setPincode(pincode);

        Instructor instructor = new Instructor();
        instructor.setName(name);
        instructor.setSalary(salary);
        instructor.setUser(user);
        instructor.setContact(contact);
        instructor.setAddress(address);

        adminDao.instructorSignUp(instructor);

        IO.println("Instructor onboarded successfully!");
    }

    public List<CourseDto> getCoursesInfo() {
        return adminDao.getCourseInfo();
    }
    public List<LearnerDto> getLearnersInfo() {
        return adminDao.getLearnersInfo();
    }
    public List<InstructorDto> getInstructorsInfo() {
        return adminDao.getInstructorsInfo();
    }
    public List<CourseDto> getCourseInfoByDepartment() {
        return adminDao.getCourseInfoByDepartment();
    }
    public List<CourseDto> getCourseInfoWithSorting() {
        return adminDao.getCourseInfoWithSorting();
    }
}