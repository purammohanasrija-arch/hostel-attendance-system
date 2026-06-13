package com.hostel.dao;

import com.hostel.model.Attendance;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    // -----------------------------
    // 1) Load ALL Attendance Records
    // -----------------------------
    public static List<Attendance> loadAttendance() {

        List<Attendance> list = new ArrayList<>();
        String query = "SELECT student_id, time, status FROM Attendance ORDER BY time ASC";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {

                int sid = rs.getInt("student_id");
                String time = rs.getString("time");
                String status = rs.getString("status");

                Attendance a = new Attendance(sid, time, status);
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // -----------------------------
    // 2) Mark Check-IN
    // -----------------------------
    public static void markCheckIn(int studentId) {

        String query = "INSERT INTO Attendance(student_id, time, status) VALUES (?, NOW(), 'CHECKIN')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // -----------------------------
    // 3) Mark Check-OUT
    // -----------------------------
    public static void markCheckOut(int studentId) {

        String query = "INSERT INTO Attendance(student_id, time, status) VALUES (?, NOW(), 'CHECKOUT')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            pst.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ---------------------------------------------------------
    // 4) Find Students Missing Check-In (FINAL CODE YOU NEED)
    // ---------------------------------------------------------
    public static List<String> findMissingCheckIns() {

        List<String> alerts = new ArrayList<>();

        String query =
                "SELECT s.room_no FROM Student s LEFT JOIN ( " +
                        "  SELECT a.student_id, a.status FROM Attendance a INNER JOIN ( " +
                        "    SELECT student_id, MAX(time) AS last_time FROM Attendance GROUP BY student_id " +
                        "  ) m ON a.student_id = m.student_id AND a.time = m.last_time " +
                        ") latest ON s.id = latest.student_id " +
                        "WHERE latest.status IS NULL OR latest.status != 'CHECKIN'";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                String room = rs.getString("room_no");
                String alert = "Alert: Room " + room + " — Student missing check-in.";
                alerts.add(alert);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return alerts;
    }
}
