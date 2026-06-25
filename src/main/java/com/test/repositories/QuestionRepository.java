package com.test.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {

	// Fetch Questions Based On Test Level
	List<Question> findByLevel(String level);

}