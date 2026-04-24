package com.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // ADD COURSE
    public void addCourse(Course c) {
        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO course VALUES (?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, c.courseId);
            ps.setString(2, c.courseName);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW COURSES
    public List<Course> viewCourses() {

        List<Course> list = new ArrayList<>();

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM course";
            PreparedStatement ps = con.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Course c = new Course(
                        rs.getInt("course_id"),
                        rs.getString("course_name")
                );

                list.add(c);
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }
}