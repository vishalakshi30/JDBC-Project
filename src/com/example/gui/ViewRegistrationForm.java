package com.example.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import com.example.*;

public class ViewRegistrationForm extends JFrame {

    JTable table;
    DefaultTableModel model;

    public ViewRegistrationForm() {

        setTitle("All Registrations");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        model = new DefaultTableModel();
        model.addColumn("Reg ID");
        model.addColumn("Student ID");
        model.addColumn("Course ID");

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadRegistrations();

        setVisible(true);
    }

    void loadRegistrations() {

        try {
            RegistrationDAO dao = new RegistrationDAO();
            List<Registration> list = dao.viewRegistrations();

            for (Registration r : list) {
                model.addRow(new Object[]{
                        r.getRegId(),
                        r.getStudentId(),
                        r.getCourseId()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }
}