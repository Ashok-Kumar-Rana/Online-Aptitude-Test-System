package com.test.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.test.entity.Student;
import com.test.services.StudentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {

	// Injecting Student Service Class to handle student related operations
	@Autowired
	private StudentService studentService;

	// Display Student Registration Page
	@GetMapping({ "/", "/register" })
	public String registerPage(Student student) {

		return "user/registration/registration-form";

	}

	// Save New Student Registration Details
	@PostMapping("/register-student")
	public String registerStudent(Student student, Model model) {

		try {

			// Calling Service Method to Register Student
			Student savedStudent = studentService.registerStudent(student);

			// Sending Student Name to Registration Success Page
			model.addAttribute(

					"studentName",

					savedStudent.getFirstName() + " " + savedStudent.getLastName()

			);

			// Sending Generated Student ID to Success Page
			model.addAttribute("studentId", savedStudent.getId());

			return "user/registration/registration-success";

		} catch (Exception e) {

			// Display Message When Email Already Exists
			model.addAttribute("msg", "Email already registered");

			return "user/registration/registration-form";

		}

	}

	// Display Student Login Page
	@GetMapping("/login")
	public String loginPage() {

		return "user/login/login-form";

	}

	// Authenticate Student Login Credentials
	@PostMapping("/login-student")
	public String loginStudent(

			Student student,

			HttpSession session,

			Model model) {

		// Checking Student Email and Password
		Student loginStudent = studentService.login(

				student.getEmail(),

				student.getPassword()

		);

		// Login Successful
		if (loginStudent != null) {

			// Creating Session for Logged In Student
			session.setAttribute(

					"studentName",

					loginStudent.getFirstName() + " " + loginStudent.getLastName()

			);

			session.setAttribute(

					"studentId",

					loginStudent.getId()

			);

			// Sending Student Details to Dashboard Page
			model.addAttribute(

					"studentName",

					loginStudent.getFirstName() + " " + loginStudent.getLastName()

			);

			model.addAttribute(

					"studentId",

					loginStudent.getId()

			);

			return "user/login/student-dashboard";

		}

		// Login Failed Message
		model.addAttribute("msg", "Invalid Email or Password");

		return "user/login/login-form";

	}

	// Student Logout Function
	@GetMapping("/logout")
	public String logout(HttpSession session, Model model) {

		// Sending Session Data Before Logout
		model.addAttribute(

				"studentName",

				session.getAttribute("studentName")

		);

		model.addAttribute(

				"studentId",

				session.getAttribute("studentId")

		);

		// Destroying Student Session
		session.invalidate();

		return "user/login/logout-success";

	}

	// Student Dashboard Page
	@GetMapping("/student-dashboard")
	public String homePage(HttpSession session, Model model) {

		// Checking Student Login Session
		if (session.getAttribute("studentId") == null) {

			return "redirect:/login";

		}

		// Sending Logged In Student Details to Dashboard
		model.addAttribute(

				"studentName",

				session.getAttribute("studentName")

		);

		model.addAttribute("studentId",session.getAttribute("studentId")

		);

		return "user/login/student-dashboard";

	}

}