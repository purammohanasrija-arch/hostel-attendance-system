package com.hostel.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import com.hostel.dao.AttendanceDAO;

public class MissingCheckInWindow extends JFrame {

    public MissingCheckInWindow() {

        setTitle("Missing Check-In Report");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] cols = {"Room No", "Alert Message"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        table.setFont(new Font("Arial", Font.PLAIN, 16));
        table.setRowHeight(28);

        JScrollPane pane = new JScrollPane(table);
        add(pane);

        // Fetch alerts from DAO
        List<String> alerts = AttendanceDAO.findMissingCheckIns();

        if (alerts.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "All students have checked in!",
                    "Info", JOptionPane.INFORMATION_MESSAGE);
        } else {
            for (String alert : alerts) {
                String room = alert.split(" ")[2];  // extract room no
                model.addRow(new Object[]{room, alert});
            }
        }

        setVisible(true);
    }
}
