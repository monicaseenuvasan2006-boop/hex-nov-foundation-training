package com.repository;

import com.dto.EnrolledCourseDto;
import com.utility.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LearnerRepository {

    public int getLearnerId(String username) {

        String sql = """
            SELECT id FROM learner
            WHERE user_id = (
                SELECT id FROM user WHERE username = ?
            )
            """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1;
    }



    public List<EnrolledCourseDto> getEnrolledCourses(int userId) {

        List<EnrolledCourseDto> list = new ArrayList<>();

        String sql = """
                SELECT l.id AS learner_id,
                       l.name AS learner_name,
                       c.id AS course_id,
                       c.name AS course_name,
                       c.fee,
                       i.name AS instructor_name,
                       d.name AS department_name
                FROM learner l
                JOIN learner_course lc ON l.id = lc.learner_id
                JOIN course c ON lc.course_id = c.id
                JOIN instructor i ON c.instructor_id = i.id
                JOIN department d ON c.department_id = d.id
                WHERE l.user_id = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                EnrolledCourseDto dto = new EnrolledCourseDto(
                        rs.getInt("learner_id"),
                        rs.getString("learner_name"),
                        rs.getInt("course_id"),
                        rs.getString("course_name"),
                        rs.getDouble("fee"),
                        rs.getString("instructor_name"),
                        rs.getString("department_name")
                );

                list.add(dto);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }


    public String enrollCourse(int learnerId, int courseId,
                               double amountPaid, String coupon) {

        String sql = "{CALL enroll(?,?,?,?)}";

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, learnerId);
            cs.setInt(2, courseId);
            cs.setDouble(3, amountPaid);
            cs.setString(4, coupon);

            boolean hasResult = cs.execute();

            if (hasResult) {
                ResultSet rs = cs.getResultSet();

                if (rs.next()) {
                    return rs.getString("message");
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return e.getMessage();
        }

        return "Enrollment failed";
    }

    public int updateLearnerDetails(int learnerId, String name,
                                    String email, String phone, String city) {

        String sql = """
                UPDATE learner l
                LEFT JOIN contact c ON l.contact_id = c.id
                LEFT JOIN address a ON l.address_id = a.id
                SET l.name = ?,
                    c.main_email = ?,
                    c.primary_contact = ?,
                    a.city = ?
                WHERE l.id = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, city);
            ps.setInt(5, learnerId);

            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int deleteEnrolledCourse(int learnerId, int courseId) {

        String sql = "DELETE FROM learner_course WHERE learner_id = ? AND course_id = ?";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, learnerId);
            ps.setInt(2, courseId);

            return ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

}