package com.test.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.Student;
import com.test.repositories.StudentRepository;
import com.test.services.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	// Injecting Student Repository To Perform Database Operations
	@Autowired
	private StudentRepository studentRepository;

	// Register New Student
	@Override
	public Student registerStudent(Student student) {

		// Checking Existing Student By Email
		Student oldStudent = studentRepository.findByEmail(student.getEmail());

		// Throw Exception If Email Already Exists
		if (oldStudent != null) {

			throw new RuntimeException("Email already registered");

		}

		// Generating Unique Student ID
		long count = studentRepository.count() + 1;

		// Creating Student ID Format
		String studentId = String.format("STJAVA%04d", count);

		// Setting Generated ID To Student Object
		student.setId(studentId);

		// Saving Student Details Into Database
		return studentRepository.save(student);

	}

	// Fetch Student Details By Email
	@Override
	public Student getStudentByEmail(String email) {

		return studentRepository.findByEmail(email);

	}

	// Authenticate Student Login
	@Override
	public Student login(String email, String password) {

		return studentRepository.findByEmailAndPassword(email, password);

	}

}