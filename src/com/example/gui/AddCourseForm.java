package com.example.gui;

import javax.swing.*;
import java.awt.*;
import com.example.Course;
import com.example.CourseDAO;

public class AddCourseForm extends JFrame {

    JTextField txtId, txtName;

    public AddCourseForm() {

        setTitle("Add Course");
        setSize(300,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Course ID"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Course Name"));
        txtName = new JTextField();
        add(txtName);

        JButton btn = new JButton("Add");
        add(btn);

        btn.addActionListener(e -> {
            try {
                Course c = new Course(
                    Integer.parseInt(txtId.getText()),
                    txtName.getText()
                );

                CourseDAO dao = new CourseDAO();
                dao.addCourse(c);

                JOptionPane.showMessageDialog(this,"Course Added");

            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        setVisible(true);
    }
}