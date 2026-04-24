package com.example.gui;

import javax.swing.*;
import java.awt.*;
import com.example.StudentDAO;

public class SearchStudentForm extends JFrame {

    JTextField txtName;
    JTextArea area;

    public SearchStudentForm() {
        setTitle("Search Student");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel();
        top.add(new JLabel("Enter Name:"));

        txtName = new JTextField(15);
        top.add(txtName);

        JButton btn = new JButton("Search");
        top.add(btn);

        add(top, BorderLayout.NORTH);

        area = new JTextArea();
        add(new JScrollPane(area), BorderLayout.CENTER);

        btn.addActionListener(e -> {
            try {
                StudentDAO dao = new StudentDAO();
                dao.searchStudent(txtName.getText());
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        setVisible(true);
    }
}