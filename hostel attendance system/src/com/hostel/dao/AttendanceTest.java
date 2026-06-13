package com.hostel.dao;

import java.util.List;
import com.hostel.model.Attendance;

public class AttendanceTest {

    public static void main(String[] args) {

        System.out.println("Fetching Attendance...\n");

        List<Attendance> list = AttendanceDAO.loadAttendance();

        if (list == null || list.isEmpty()) {
            System.out.println("No attendance records found!");
            return;
        }

        for (Attendance a : list) {
            System.out.println(a);
        }
    }
}

