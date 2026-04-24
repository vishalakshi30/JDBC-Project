package com.example.gui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        setTitle("Student Course Registration");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 10, 10));

        JButton btn1 = new JButton("Add Student");
        btn1.addActionListener(e -> new AddStudentForm());
        JButton btn2 = new JButton("View Students");
        btn2.addActionListener(e -> new ViewStudentsForm());
        JButton btn3 = new JButton("Search Student");
        btn3.addActionListener(e->new SearchStudentForm());
        JButton btn4 = new JButton("Add Course");
        btn4.addActionListener(e->new AddCourseForm());
        JButton btn5 = new JButton("View Courses"); 
        btn5.addActionListener(e->new ViewCourseForm());
        JButton btn6 = new JButton("Register Course");
        btn6.addActionListener(e->new RegistrationForm() );
        JButton btn7 = new JButton("View Registrations");
        btn7.addActionListener(e->new ViewRegistrationForm());
        JButton btn8 = new JButton("Exit");
        btn8.addActionListener(e->System.exit(0));

        panel.add(btn1);
        panel.add(btn2);
        panel.add(btn3);
        panel.add(btn4);
        panel.add(btn5);
        panel.add(btn6);
        panel.add(btn7);
        panel.add(btn8);

        add(panel);

        btn8.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainFrame();
    }
}