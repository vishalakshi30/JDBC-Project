package com.example;

public class Student {
	    int studentId;
	    public String name;
	    public String email;

	    // Constructor
	    public Student(int studentId, String name, String email) {
	        this.studentId = studentId;
	        this.name = name;
	        this.email = email;
	    }
	    public int getId() {
	    	return studentId;
	    	
	    }
	    public String getName() {
	    	return name;
	    }
	    public String getEmail() {
	    	return email;
	    }
	

}
