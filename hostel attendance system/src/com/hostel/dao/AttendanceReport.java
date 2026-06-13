package com.hostel.dao;

import java.sql.*;
import java.util.*;

public class AttendanceReport {

    public static void main(String[] args) {

        String query = "SELECT s.id, s.name, s.room_no, a.time, a.status " +
                       "FROM Student s JOIN Attendance a ON s.id = a.student_id " +
                       "ORDER BY a.time ASC";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String room = rs.getString("room_no");
                Timestamp time = rs.getTimestamp("time");
                String status = rs.getString("status");

                System.out.println(name + " (Room " + room + ") → " +
                                   time + " → " + status);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
