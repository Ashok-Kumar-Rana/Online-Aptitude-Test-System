package com.test.services.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.entity.Manager;
import com.test.repositories.ManagerRepository;
import com.test.services.ManagerServices;

@Service
public class ManagerServiceImpl implements ManagerServices {

	// Injecting Manager Repository To Perform Database Operations
	@Autowired
	private ManagerRepository managerRepository;

	// Generate Unique Manager ID
	@Override
	public String generateManagerId() {

		// Counting Existing Managers
		long count = managerRepository.count();

		// Creating Manager ID Format
		return String.format("MGR%04d", count + 1);

	}

	// Save Manager Details Into Database
	@Override
	public Manager saveManager(Manager manager) {

		// Checking Manager ID Before Saving
		if (manager.getManagerId() == null) {

			// Automatically Generating Manager ID
			manager.setManagerId(generateManagerId());

		}

		return managerRepository.save(manager);

	}

}