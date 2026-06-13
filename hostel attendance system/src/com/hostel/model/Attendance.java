package com.hostel.model;

public class Attendance {

    private int studentId;
    private String time;
    private String status;

    public Attendance(int studentId, String time, String status) {
        this.studentId = studentId;
        this.time = time;
        this.status = status;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }
}
