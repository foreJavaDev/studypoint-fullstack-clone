/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Models.StudentSignUp;


/**
 * 
 */

@Controller
public class PermitedGetEndpoints {
	
	@GetMapping("/studypoint.ca.za")
	public String handleDashboard() {
		
		return "index";
	}
	
	@GetMapping("/about")
	public String handleAbout() {
		return "Terms-Policy";
	}
	
	@GetMapping("/terms-policy")
	public String handlePolicies() {
		return "Terms-Policy";
	}
	
	
	@GetMapping("/login")
	public String handleLogin() {	
		
		return "Login";
	}
	
	
	@GetMapping("/sign-up")
	public String handleSignUp(Model model) {
		 
		StudentSignUp studentSignUp = new StudentSignUp();
		model.addAttribute("userUp", studentSignUp);
		
		return "SignUp";
	}
	
	
	@GetMapping("/register")
	public String handleRegistration(Model model) {
		
		Student student = new Student();
		model.addAttribute("userForm", student);
		
		return "Register";
	}
	
	
	@GetMapping("/registration/accepted")
	public String handleRegistrationConfirmation() {
		
		return "RegistrationConfirmed";
	}
	
	@GetMapping("/checkAuth")
	@ResponseBody
	public ResponseEntity<String> checkAuth() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth != null && auth.isAuthenticated() && !(auth instanceof AnonymousAuthenticationToken)) {
			return ResponseEntity.ok("Authenticated");
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Not authenticated");
		}
	}

}
