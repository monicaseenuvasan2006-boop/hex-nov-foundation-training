package com.repository;

import com.dto.CourseDto;
import com.dto.LearnerDto;
import com.dto.InstructorDto;
import com.dto.CourseInstructorStatDto;

import com.utility.DBConnection;
import com.model.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdminRepository {

    public List<CourseDto> getCourseInfo() {
        List<CourseDto> list = new ArrayList<>();
        try(Connection con = DBConnection.dbConnect()){
            String sql = """
                    select c.id as course_id,
                    c.name as course_name,
                    c.fee,
                    i.name as instructor_name,
                    d.name as department_name
                    from course c
                    JOIN instructor i ON c.instructor_id = i.id
                    JOIN department d ON c.department_id = d.id
                    """;               //"""...""" is the txt block

            PreparedStatement stmt = con.prepareStatement(sql); //it sends the sql txt to mysql and not run it...it is like the handing over the ordered slip
            ResultSet rst = stmt.executeQuery();     //executequery() will run it and rst stores the table of rows MySQL sends back after executing the sql query
            while(rst.next()){
                CourseDto dto = new CourseDto(
                        rst.getInt("course_id"),
                        rst.getString("course_name"),
                        rst.getDouble("fee"),
                        rst.getString("instructor_name"),
                        rst.getString("department_name")
                );
                list.add(dto);
            }
        }
        catch(SQLException e){
            System.out.println("Operation denied");
            // e.printStackTrace();
        }
        return list;
    }

    public List<LearnerDto> getLearnersInfo() {

        List<LearnerDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect()) {

            String sql = """
                SELECT
                    l.id AS learner_id,
                    l.name AS learner_name,
                    u.username,
                    c.main_email AS email,
                    COALESCE(a.city, 'Not Provided') AS city
                FROM learner l
                JOIN user u ON l.user_id = u.id
                LEFT JOIN contact c ON l.contact_id = c.id
                LEFT JOIN address a ON l.address_id = a.id
                """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();

            while (rst.next()) {

                LearnerDto dto = new LearnerDto(
                        rst.getInt("learner_id"),
                        rst.getString("learner_name"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );

                list.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<InstructorDto> getInstructorsInfo() {

        List<InstructorDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect()) {

            String sql = """
                SELECT
                    i.id AS instructor_id,
                    i.name AS instructor_name,
                    i.salary,
                    u.username,
                    COALESCE(C.main_email,'Not Provided') AS email,
                    COALESCE(a.city, 'Not Provided') AS city
                FROM instructor i
                JOIN user u ON i.user_id = u.id
                LEFT JOIN contact c ON i.contact_id = c.id
                LEFT JOIN address a ON i.address_id = a.id
                """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rst = stmt.executeQuery();

            while (rst.next()) {

                InstructorDto dto = new InstructorDto(
                        rst.getInt("instructor_id"),
                        rst.getString("instructor_name"),
                        rst.getDouble("salary"),
                        rst.getString("username"),
                        rst.getString("email"),
                        rst.getString("city")
                );

                list.add(dto);
            }

        } catch (SQLException e) {
            System.out.println("Operation denied");
            e.printStackTrace();
        }

        return list;
    }

    public void instructorSignUp(Instructor instructor) {

        String userSql = """
            INSERT INTO user(username, password, role, is_active)
            VALUES (?, ?, ?, ?)
            """;

        String contactSql = """
            INSERT INTO contact(primary_contact, main_email)
            VALUES (?, ?)
            """;

        String addressSql = """
            INSERT INTO address(city, state, pincode)
            VALUES (?, ?, ?)
            """;

        String instructorSql = """
            INSERT INTO instructor(name, salary, user_id, contact_id, address_id)
            VALUES (?, ?, ?, ?, ?)
            """;

        try (Connection con = DBConnection.dbConnect()) {

            con.setAutoCommit(false);

            try {

                // 1. Insert User
                User user = instructor.getUser();

                long userId;

                try (PreparedStatement pstmt = con.prepareStatement(
                        userSql, Statement.RETURN_GENERATED_KEYS)) {

                    pstmt.setString(1, user.getUsername());
                    pstmt.setString(2, user.getPassword());
                    pstmt.setString(3, user.getRole().toString());
                    pstmt.setBoolean(4, user.isActive());

                    pstmt.executeUpdate();

                    try (ResultSet rst = pstmt.getGeneratedKeys()) {
                        if (!rst.next()) {
                            throw new SQLException("User ID not generated");
                        }

                        userId = rst.getLong(1);
                    }
                }

                // 2. Insert Contact
                Contact contact = instructor.getContact();

                long contactId;

                try (PreparedStatement pstmt = con.prepareStatement(
                        contactSql, Statement.RETURN_GENERATED_KEYS)) {

                    pstmt.setString(1, contact.getPrimaryContact());
                    pstmt.setString(2, contact.getPrimaryEmail());

                    pstmt.executeUpdate();

                    try (ResultSet rst = pstmt.getGeneratedKeys()) {
                        if (!rst.next()) {
                            throw new SQLException("Contact ID not generated");
                        }

                        contactId = rst.getLong(1);
                    }
                }

                // 3. Insert Address
                Address address = instructor.getAddress();

                long addressId;

                try (PreparedStatement pstmt = con.prepareStatement(
                        addressSql, Statement.RETURN_GENERATED_KEYS)) {

                    pstmt.setString(1, address.getCity());
                    pstmt.setString(2, address.getState());
                    pstmt.setString(3, address.getPincode());

                    pstmt.executeUpdate();

                    try (ResultSet rst = pstmt.getGeneratedKeys()) {
                        if (!rst.next()) {
                            throw new SQLException("Address ID not generated");
                        }

                        addressId = rst.getLong(1);
                    }
                }

                // 4. Insert Instructor
                try (PreparedStatement pstmt = con.prepareStatement(instructorSql)) {

                    pstmt.setString(1, instructor.getName());
                    pstmt.setDouble(2, instructor.getSalary());
                    pstmt.setLong(3, userId);
                    pstmt.setLong(4, contactId);
                    pstmt.setLong(5, addressId);

                    pstmt.executeUpdate();
                }

                // Commit transaction
                con.commit();

            } catch (SQLException e) {

                con.rollback();
                throw e;
            }

        } catch (SQLException e) {

            throw new RuntimeException("Instructor onboarding failed: " + e.getMessage(), e);
        }
    }

    public List<CourseInstructorStatDto> getCourseInstructorStat(){
        List<CourseInstructorStatDto> list=new ArrayList<>();
        try(Connection con=DBConnection.dbConnect()){
            String sql= """
                   select i.name,count(c.id) as num_of_courses from course c
                   JOIN instructor i ON c.instructor_id=i.id group by i.name
                   """;
            PreparedStatement stmt=con.prepareStatement(sql);
            ResultSet rst=stmt.executeQuery();
            while(rst.next()){
                CourseInstructorStatDto dto=new CourseInstructorStatDto(rst.getString("name"),rst.getInt("num_of_courses"));
                list.add(dto);
            }
        }
        catch (Exception e){
            e.printStackTrace();
            System.out.println(e.getMessage());
        }
        return list;
    }

}