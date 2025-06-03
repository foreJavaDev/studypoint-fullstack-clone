package com.foreDev.it.StudyPointSchoolSystem.Services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.foreDev.it.StudyPointSchoolSystem.Pojos.ShareStoryForm;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentRegRepo;
import com.foreDev.it.StudyPointSchoolSystem.Security.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletRequest;

import com.foreDev.it.StudyPointSchoolSystem.DTOs.ShareStoryDTO;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;

@Service
public class StudentShareStory {
	
	private StudentRegRepo studentRegRepo;
    private final JavaMailSender javaMailSender;

    
    public StudentShareStory(JavaMailSender javaMailSender,StudentRegRepo studentRegRepo) {
        this.javaMailSender = javaMailSender;
		this.studentRegRepo = studentRegRepo;
    }

    public ResponseEntity<String> shareStudentStory(ShareStoryForm form /*, Student student*/) {
        if (form == null || form.getStory() == null || form.getStory().isBlank()) {
            return new ResponseEntity<>("No story provided", HttpStatus.FORBIDDEN);
        }
        
        /// Get Authenticated user details
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        
        if (authentication == null || !authentication.isAuthenticated()) {
            return new ResponseEntity<>("Unauthorized", HttpStatus.FORBIDDEN);
        }

        String username = authentication.getName();
        Student student = studentRegRepo.findByUsername(username);
        if (student == null) {
            return new ResponseEntity<>("Student not found", HttpStatus.FORBIDDEN);
        }

        String email = student.getEmail();
        System.out.println(email);

        // Construct DTO with the actual student
        ShareStoryDTO shareStoryDTO = new ShareStoryDTO();
        shareStoryDTO.setStory(form.getStory());
        shareStoryDTO.setFrom(email); 

        // Compose and send email
        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(shareStoryDTO.getTo());
        mailMessage.setReplyTo(shareStoryDTO.getFrom());
        mailMessage.setSubject("Story Shared By::"+" "+shareStoryDTO.getFrom());
        mailMessage.setText(shareStoryDTO.getStory());
        

        javaMailSender.send(mailMessage);

        return new ResponseEntity<>("Story shared successfully", HttpStatus.OK);
    }
}

























































