package com.example.gui;

import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    JTextField txtStudentId, txtCourseId;

    public RegistrationForm() {

        setTitle("Register Course");
        setSize(300,200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(3,2,10,10));

        add(new JLabel("Student ID"));
        txtStudentId = new JTextField();
        add(txtStudentId);

        add(new JLabel("Course ID"));
        txtCourseId = new JTextField();
        add(txtCourseId);

        JButton btn = new JButton("Register");
        add(btn);

        btn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,"Registered Successfully");
        });

        setVisible(true);
    }
}