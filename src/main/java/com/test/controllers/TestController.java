package com.test.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.test.entity.Question;
import com.test.entity.Result;
import com.test.repositories.QuestionRepository;
import com.test.repositories.ResultRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class TestController {

	// Injecting Question Repository to fetch test questions
	@Autowired
	private QuestionRepository questionRepository;

	// Injecting Result Repository to save test result
	@Autowired
	private ResultRepository resultRepository;

	// Start Test Page According to Selected Level
	@GetMapping("/start-test/{level}")
	public String startTest(

			@PathVariable String level,

			Model model) {

		// Fetch Questions Based on Test Level
		List<Question> questions = questionRepository.findByLevel(level);

		// Sending Questions and Level to Test Page
		model.addAttribute("questions", questions);

		model.addAttribute("level", level);

		return "test/test-page";

	}

	// Submit Test and Calculate Result
	@PostMapping("/submit-test")
	public String submitTest(

			@RequestParam Map<String, String> answers,

			@RequestParam String level,

			HttpSession session,

			Model model) {

		// Checking Student Login Session
		Object studentObj = session.getAttribute("studentId");

		if (studentObj == null) {

			return "redirect:/login";

		}

		// Getting Logged In Student ID
		String studentId = studentObj.toString();

		// Fetching Questions For Selected Level
		List<Question> questions = questionRepository.findByLevel(level);

		// Total Number of Questions
		int totalQuestion = questions.size();

		// Initial Correct Answer Count
		int correct = 0;

		// Checking User Answers With Correct Answers
		for (Question q : questions) {

			String userAnswer = answers.get("q" + q.getId());

			if (userAnswer != null

					&& userAnswer.equalsIgnoreCase(q.getCorrectAnswer())) {

				correct++;

			}

		}

		// Calculating Wrong Answers
		int wrong = totalQuestion - correct;

		// Calculating Percentage
		double percentage = 0;

		if (totalQuestion > 0) {

			percentage = (correct * 100.0) / totalQuestion;

		}

		// Creating Result Object
		Result result = new Result();

		// Setting Test Result Details
		result.setStudentId(studentId);

		result.setTotalQuestion(totalQuestion);

		result.setCorrectAnswer(correct);

		result.setWrongAnswer(wrong);

		result.setPercentage(percentage);

		result.setScore(correct * 2);

		result.setLevel(level);

		// Saving Result Into Database
		resultRepository.save(result);

		// Sending Success Message
		model.addAttribute(

				"message",

				"Test Submitted Successfully"

		);

		return "test/submitted-test";

	}

}