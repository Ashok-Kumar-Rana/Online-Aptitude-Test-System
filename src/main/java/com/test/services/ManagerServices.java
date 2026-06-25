package com.test.services;

import com.test.entity.Manager;

public interface ManagerServices {

	// Save Manager Details
	Manager saveManager(Manager manager);

	// Generate Unique Manager ID Automatically
	String generateManagerId();

}