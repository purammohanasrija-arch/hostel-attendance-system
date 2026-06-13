package com.hostel.dao;

public class MarkTest {

    public static void main(String[] args) {

        // testing check-in and check-out
        AttendanceDAO.markCheckIn(1);   // student 1 check-in
        AttendanceDAO.markCheckOut(1);  // student 1 check-out

        AttendanceDAO.markCheckIn(2);   // student 2 check-in
    }
}
