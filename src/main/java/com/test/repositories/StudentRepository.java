package com.test.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Student;

public interface StudentRepository extends JpaRepository<Student, String> {

	// Find Student Details By Email
	Student findByEmail(String email);

	// Find Student For Login Authentication Using Email And Password
	Student findByEmailAndPassword(String email, String password);

}