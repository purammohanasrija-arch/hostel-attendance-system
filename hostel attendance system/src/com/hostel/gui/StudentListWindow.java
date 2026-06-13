package com.hostel.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import com.hostel.dao.StudentDAO;
import com.hostel.model.Student;

public class StudentListWindow extends JFrame {

    public StudentListWindow() {

        setTitle("Student List");
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] cols = {"ID", "Name", "Room"};

        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        add(pane);

        List<Student> list = StudentDAO.loadStudents();

        for (Student s : list) {
            model.addRow(new Object[] { s.getId(), s.getName(), s.getRoom() });
        }

        setVisible(true);
    }
}

