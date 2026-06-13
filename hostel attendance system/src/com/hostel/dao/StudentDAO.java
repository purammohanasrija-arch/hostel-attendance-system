package com.hostel.dao;

import com.hostel.model.Student;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {

    public static List<Student> loadStudents() {

        List<Student> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM Student")) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");   // FIXED
                String room = rs.getString("room_no");

                Student s = new Student(id, name, room);
                list.add(s);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

