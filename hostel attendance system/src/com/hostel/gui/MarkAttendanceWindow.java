package com.hostel.gui;

import javax.swing.*;
import java.awt.*;
import com.hostel.dao.AttendanceDAO;

public class MarkAttendanceWindow extends JFrame {

    public MarkAttendanceWindow() {

        setTitle("Mark Attendance");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(240,248,255));

        JLabel lbl = new JLabel("Student ID:");
        lbl.setBounds(40, 40, 100, 25);
        add(lbl);

        JTextField txt = new JTextField();
        txt.setBounds(150, 40, 150, 25);
        add(txt);

        JButton in = new JButton("CHECK-IN");
        in.setBounds(40, 100, 120, 40);
        add(in);

        JButton out = new JButton("CHECK-OUT");
        out.setBounds(180, 100, 120, 40);
        add(out);

        in.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txt.getText());
                AttendanceDAO.markCheckIn(id);
                JOptionPane.showMessageDialog(this, "Check-IN Success");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        });

        out.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txt.getText());
                AttendanceDAO.markCheckOut(id);
                JOptionPane.showMessageDialog(this, "Check-OUT Success");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid ID");
            }
        });

        setVisible(true);
    }
}

