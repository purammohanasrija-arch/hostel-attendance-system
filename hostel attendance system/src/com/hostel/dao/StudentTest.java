package com.hostel.dao;

import java.util.List;
import com.hostel.model.Student;

public class StudentTest {

    public static void main(String[] args) {

        System.out.println("Fetching Students...\n");

        // Fetch list from DB
        List<Student> list = StudentDAO.loadStudents();

        if (list == null || list.isEmpty()) {
            System.out.println("No students found in database!");
            return;
        }

        for (Student s : list) {
            System.out.println(s);
        }
    }
}



