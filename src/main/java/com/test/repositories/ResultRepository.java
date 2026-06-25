package com.test.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Result;

public interface ResultRepository extends JpaRepository<Result, Long> {

	// Fetch Test Results By Student ID
	List<Result> findByStudentId(String studentId);

}