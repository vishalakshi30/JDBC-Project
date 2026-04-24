package com.example.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.example.Course;
import com.example.CourseDAO;

public class ViewCourseForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewCourseForm() {

        setTitle("All Courses");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.addColumn("Course ID");
        model.addColumn("Course Name");

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadCourses();

        setVisible(true);
    }

    void loadCourses() {

        try {
            CourseDAO dao = new CourseDAO();
            List<Course> list = dao.viewCourses();

            for (Course c : list) {
                model.addRow(new Object[]{
                        c.getCourseId(),
                        c.getCourseName()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}