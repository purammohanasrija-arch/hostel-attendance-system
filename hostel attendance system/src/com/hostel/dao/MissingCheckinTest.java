package com.hostel.dao;

import java.util.List;

public class MissingCheckinTest {

    public static void main(String[] args) {

        System.out.println("Checking Missing Check-ins...\n");

        List<String> alerts = AttendanceDAO.findMissingCheckIns();

        if (alerts.isEmpty()) {
            System.out.println("No missing check-ins! All students are safe.");
        } else {
            for (String msg : alerts) {
                System.out.println(msg);
            }
        }
    }
}

