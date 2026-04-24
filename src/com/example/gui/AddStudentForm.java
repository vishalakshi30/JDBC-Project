package com.example.gui;

import javax.swing.*;
import java.awt.*;
import com.example.Student;
import com.example.StudentDAO;

public class AddStudentForm extends JFrame {

    JTextField txtId, txtName, txtEmail;

    public AddStudentForm() {

        setTitle("Add Student");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(4,2,10,10));

        add(new JLabel("ID"));
        txtId = new JTextField();
        add(txtId);

        add(new JLabel("Name"));
        txtName = new JTextField();
        add(txtName);

        add(new JLabel("Email"));
        txtEmail = new JTextField();
        add(txtEmail);

        JButton btnSave = new JButton("Save");
        add(btnSave);

        btnSave.addActionListener(e -> saveStudent());

        setVisible(true);
    }

    void saveStudent() {
        try {
            int id = Integer.parseInt(txtId.getText());
            String name = txtName.getText();
            String email = txtEmail.getText();

            Student s = new Student(id, name, email);
            StudentDAO dao = new StudentDAO();
            dao.addStudent(s);

            JOptionPane.showMessageDialog(this, "Student Added!");

        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }
}