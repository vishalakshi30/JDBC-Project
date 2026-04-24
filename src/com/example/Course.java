package com.example;

public class Course {

    public int courseId;
    public String courseName;

    // Constructor
    public Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    // Getter methods
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
}