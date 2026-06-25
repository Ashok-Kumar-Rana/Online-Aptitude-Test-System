package com.test.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.test.entity.Manager;
import com.test.entity.Result;
import com.test.entity.Student;

import com.test.repositories.ManagerRepository;
import com.test.repositories.ResultRepository;
import com.test.repositories.StudentRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class ManagerController {

	@Autowired
	private ManagerRepository managerRepository;

	@Autowired
	private ResultRepository resultRepository;

	@Autowired
	private StudentRepository studentRepository;

	// Manager Login Page
	@GetMapping("/manager-login")
	public String managerLoginPage() {

		return "user/login/manager-login";
	}

	// Manager Login Authentication
	@PostMapping("/manager-login")
	public String managerLogin(

			@RequestParam String email,

			@RequestParam String password,

			HttpSession session,

			Model model) {

		Manager manager = managerRepository.findByEmailAndPassword(email, password);

		if (manager != null) {

			session.setAttribute("manager", manager);

			return "redirect:/manager-dashboard";

		}

		model.addAttribute("msg", "Invalid Email or Password");

		return "user/login/manager-login";

	}

	// Manager Dashboard
	@GetMapping("/manager-dashboard")
	public String dashboard(

			HttpSession session,

			Model model) {

		Manager manager = (Manager) session.getAttribute("manager");

		if (manager == null) {

			return "redirect:/manager-login";

		}

		model.addAttribute("manager", manager);

		return "user/login/manager-dashboard";

	}

	// Search Student Details
	@PostMapping("/manager-dashboard/search-student")
	public String searchStudent(

			@RequestParam("studentId") String studentId,

			HttpSession session,

			Model model) {

		Manager manager = (Manager) session.getAttribute("manager");

		if (manager == null) {

			return "redirect:/manager-login";

		}

		model.addAttribute("manager", manager);

		Student student = studentRepository.findById(studentId).orElse(null);

		if (student != null) {

			List<Result> results = resultRepository.findByStudentId(studentId);

			model.addAttribute("student", student);

			model.addAttribute("results", results);

		}

		else {

			model.addAttribute("msg", "Student Not Found");

		}

		return "user/login/manager-dashboard";

	}

	// Manager Logout
	@GetMapping("/manager-logout")
	public String logout(HttpSession session) {

		session.invalidate();

		return "redirect:/login";

	}

}