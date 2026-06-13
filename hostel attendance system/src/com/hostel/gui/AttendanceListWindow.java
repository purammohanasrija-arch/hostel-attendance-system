package com.hostel.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

import com.hostel.dao.AttendanceDAO;
import com.hostel.model.Attendance;

public class AttendanceListWindow extends JFrame {

    public AttendanceListWindow() {

        setTitle("Attendance Report");
        setExtendedState(MAXIMIZED_BOTH);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        // Table setup
        String[] cols = {"Student ID", "Date/Time", "Status"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        add(pane);

        // Load attendance
        List<Attendance> list = AttendanceDAO.loadAttendance();
        for (Attendance a : list) {
            model.addRow(new Object[] {
                    a.getStudentId(),
                    a.getTime(),
                    a.getStatus()
            });
        }

        // ---- NEW PART: Missing Check-In Alerts ----
        List<String> alerts = AttendanceDAO.findMissingCheckIns();

        if (!alerts.isEmpty()) {
            StringBuilder msg = new StringBuilder();

            for (String s : alerts) {
                msg.append(s).append("\n");
            }

            JOptionPane.showMessageDialog(
                    this,
                    msg.toString(),
                    "Missing Check-In Alerts",
                    JOptionPane.WARNING_MESSAGE
            );
        }

        setVisible(true);
    }
}
