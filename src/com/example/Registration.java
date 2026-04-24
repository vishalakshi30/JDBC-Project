package com.example;

public class Registration {

    public int regId;
    public int studentId;
    public int courseId;

    public Registration(int regId, int studentId, int courseId) {
        this.regId = regId;
        this.studentId = studentId;
        this.courseId = courseId;
    }

    public int getRegId() {
        return regId;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourseId() {
        return courseId;
    }
}