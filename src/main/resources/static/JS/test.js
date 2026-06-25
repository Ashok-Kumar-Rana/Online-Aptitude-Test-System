// Check Password And Confirm Password Match
function matchPassword() {



	var password = document.getElementById("password").value;

	var rpassword = document.getElementById("rpassword").value;



	if (password !== rpassword) {



		alert("Repeat password does not match with password");

		return false;



	}



	return true;


}






// Validate Password Strength
function validatePassword() {



	var password = document.getElementById("password").value;

	var message = document.getElementById("message");




	// Password Pattern: Minimum 8 Characters, Uppercase, Lowercase, Number And Special Character
	var pattern = /^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$/;





	// Check Empty Password
	if (password === "") {



		message.style.color = "red";

		message.innerHTML = "Password is required";

		return false;



	}

	else if (!pattern.test(password)) {



		// Show Password Requirement Message
		message.style.color = "red";

		message.innerHTML =
			"Password must contain 8 characters, uppercase, lowercase, number and special character";



		return false;



	}

	else {



		// Password Is Strong
		message.style.color = "green";

		message.innerHTML = "Strong password";



		return true;

	}


}








// Validate Password And Confirm Password Matching
function validatePasswordMatch() {



	var password = document.getElementById("password").value;

	var confirmPassword = document.getElementById("rpassword").value;

	var message = document.getElementById("matchMessage");





	// Check Empty Confirm Password
	if (confirmPassword === "") {



		message.innerHTML = "";

		return;



	}





	// Password Match Check
	if (password === confirmPassword) {



		message.style.color = "green";

		message.innerHTML = "Password matched";



	}

	else {



		message.style.color = "red";

		message.innerHTML = "Password does not match";



	}


}









// Validate Email Format
function validateEmail() {



	var email = document.getElementById("email").value;

	var message = document.getElementById("emailMessage");





	// Email Validation Pattern
	var emailPattern =
		/^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;






	// Check Empty Email
	if (email === "") {



		message.style.color = "red";

		message.innerHTML = "Email is required";

		return false;



	}






	// Check Email Format
	if (emailPattern.test(email)) {



		message.style.color = "green";

		message.innerHTML = "Valid email";



		return true;



	}

	else {



		message.style.color = "red";

		message.innerHTML = "Invalid email format";



		return false;



	}


}