/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.util.Random;


import java.util.UUID;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.foreDev.it.StudyPointSchoolSystem.DTOs.EmailsDTO;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentRegRepo;

/**
 * 
 */

@Service
public class StudentRegisterService {

	private JavaMailSender javaMailSender;
	private StudentRegRepo studentRegRepo;
	
	
	public StudentRegisterService(JavaMailSender javaMailSender, StudentRegRepo studentRegRepo) {
		
		this.javaMailSender = javaMailSender;
		this.studentRegRepo = studentRegRepo;
	}

	
	@Value("${spring.mail.username}")
	private String fromMailId;
	
	private static final String USERNAME_PREFIX = "SN";
    private static final int NUMERIC_PART_LENGTH = 7;
	
	

	public ResponseEntity<String> enrollStudent(Student student) {
		
		boolean emailStatus = studentRegRepo.existsByEmail(student.getEmail());
		
		
		if(emailStatus) {
			return new ResponseEntity<>(HttpStatus.CONFLICT);
		}
		
		String username = generateUniqueUsername();
		student.setUsername(username);
		studentRegRepo.save(student);
		// Send email to student with registration link
		reachOutStudentsByEmail(student.getEmail(),student.getFirstName(), username);
		return new ResponseEntity<>(HttpStatus.CREATED);
	}
	

	
	private void reachOutStudentsByEmail(String email, String firstName, String username) {
		
		SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
		EmailsDTO emailsModel = new EmailsDTO();
		UUID signUpUUID = UUID.randomUUID();
		String signUpLink = "http://localhost:5113/sign-up?username="+signUpUUID +"\n"+"username: "+ username;
		
		emailsModel.setEmailDetails(email, firstName, signUpLink);
		simpleMailMessage.setFrom(fromMailId);
		simpleMailMessage.setTo(emailsModel.getTo());
		simpleMailMessage.setSubject(emailsModel.getSubject());
		simpleMailMessage.setText(emailsModel.getMessage());
		
		javaMailSender.send(simpleMailMessage);
	}
	
	 public String generateUniqueUsername() {
	        Random random = new Random();
	        StringBuilder sb = new StringBuilder(USERNAME_PREFIX);
	        for (int i = 0; i < NUMERIC_PART_LENGTH; i++) {
	            sb.append(random.nextInt(10)); // Generates a random number between 0 and 9
	        }
	        System.out.println("here is the student username" + sb.toString());
	        return sb.toString();
	  }
}
