package com.hostel.gui;

import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {

        setTitle("Hostel Dashboard");
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("Hostel Attendance System");
        title.setFont(new Font("Arial", Font.BOLD, 34));
        title.setBounds(400, 40, 600, 40);
        add(title);

        // ---------------------------------------
        // 1) Mark Attendance button
        // ---------------------------------------
        JButton btn1 = new JButton("Mark Attendance");
        btn1.setBounds(450, 150, 250, 60);
        btn1.setFont(new Font("Arial", Font.BOLD, 20));
        add(btn1);

        // ---------------------------------------
        // 2) Student List button
        // ---------------------------------------
        JButton btn2 = new JButton("Student List");
        btn2.setBounds(450, 250, 250, 60);
        btn2.setFont(new Font("Arial", Font.BOLD, 20));
        add(btn2);

        // ---------------------------------------
        // 3) Attendance Report button
        // ---------------------------------------
        JButton btn3 = new JButton("Attendance Report");
        btn3.setBounds(450, 350, 250, 60);
        btn3.setFont(new Font("Arial", Font.BOLD, 20));
        add(btn3);

        // ---------------------------------------
        // 4) Missing Check-In Report button (NEW)
        // ---------------------------------------
        JButton btn4 = new JButton("Missing Check-In Report");
        btn4.setBounds(450, 450, 250, 60);
        btn4.setFont(new Font("Arial", Font.BOLD, 20));
        add(btn4);

        // ---------------------------------------
        // Button Actions
        // ---------------------------------------
        btn1.addActionListener(e -> new MarkAttendanceWindow());
        btn2.addActionListener(e -> new StudentListWindow());
        btn3.addActionListener(e -> new AttendanceListWindow());
        btn4.addActionListener(e -> new MissingCheckInWindow());   // FINAL STEP

        setVisible(true);
    }
}
