package com.test.services;

import com.test.entity.Student;

public interface StudentService {

	// Register New Student Details
	Student registerStudent(Student student);

	// Fetch Student Details By Email
	Student getStudentByEmail(String email);

	// Authenticate Student Login Using Email And Password
	Student login(String email, String password);

}