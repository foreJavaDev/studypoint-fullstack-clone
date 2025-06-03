/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import java.io.IOException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Models.StudentSignUp;
import com.foreDev.it.StudyPointSchoolSystem.Services.StudentRegisterService;
import com.foreDev.it.StudyPointSchoolSystem.Services.StudentsSignUpService;

import jakarta.servlet.http.HttpServletResponse;

/**
 * 
 */
@Controller
public class PermittedPostEndPoints {
	
	private StudentRegisterService studentRegisterService;
	private StudentsSignUpService studentsSignUpService;


	public PermittedPostEndPoints(StudentRegisterService studentRegisterService,
			StudentsSignUpService studentsSignUpService) {
		
		this.studentRegisterService = studentRegisterService;
		this.studentsSignUpService = studentsSignUpService;
	}


	@PostMapping("/studentRegistration")
	public void enrollStudent(@ModelAttribute("userForm") Student student, HttpServletResponse response) throws IOException {
	    
		ResponseEntity<String> result = studentRegisterService.enrollStudent(student);
	    
	    if (result.getStatusCode() == HttpStatus.CREATED) {
	        response.sendRedirect("/registration/accepted");
	    } 
	    else {
	        response.sendRedirect("/login");
	    }
	}
	
	@PostMapping("/signup")
	public void handleSignUp(@ModelAttribute ("userUp") StudentSignUp studentSignUp, HttpServletResponse servletResponse) throws IOException {
		
		ResponseEntity<String> result =  studentsSignUpService.SignUpImp(studentSignUp);
		
		if(result.getStatusCode() == HttpStatus.CREATED) {
			servletResponse.sendRedirect("/login");
		}
		
		else {
			servletResponse.sendRedirect("/sign-up");
		}
	}
}
