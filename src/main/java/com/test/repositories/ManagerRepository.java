package com.test.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.Manager;

public interface ManagerRepository extends JpaRepository<Manager, Long> {

	// Find Manager By Email and Password For Login Authentication
	Manager findByEmailAndPassword(String email, String password);

}