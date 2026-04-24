package com.example.gui;

import javax.swing.*;
import java.awt.BorderLayout;
import javax.swing.table.DefaultTableModel;
import java.util.List;

import com.example.Student;
import com.example.StudentDAO;

public class ViewStudentsForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewStudentsForm() {

        setTitle("All Students");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Name");
        model.addColumn("Email");

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadStudents();

        setVisible(true);
    }
  

    void loadStudents() {
        try {
            StudentDAO dao = new StudentDAO();
            List<Student> list = dao.viewStudents();

            for (Student s : list) {
                model.addRow(new Object[]{
                    s.getId(),
                    s.getName(),
                    s.getEmail()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}
    