package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {

    // REGISTER STUDENT TO COURSE
    public void registerStudent(Registration r) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO registration(student_id, course_id) VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, r.studentId);
            ps.setInt(2, r.courseId);

            ps.executeUpdate();

            System.out.println("Registration Successful!");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW ALL REGISTRATIONS
    public List<Registration> viewRegistrations() {

        List<Registration> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM registration";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Registration r = new Registration(
                        rs.getInt("reg_id"),
                        rs.getInt("student_id"),
                        rs.getInt("course_id")
                );

                list.add(r);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }
}