/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Services.AdminRequestsService;
import com.foreDev.it.StudyPointSchoolSystem.Services.FileStorageService;

/**
 * 
 */

@Controller
public class AdminGetRequests {
	
	@Autowired
	AdminRequestsService adminRequestsService;
	
	private FileStorageService fileStorageService;
	
	public AdminGetRequests(FileStorageService fileStorageService) {
		
		this.fileStorageService = fileStorageService;
	}
	
	@GetMapping("/admin")
    public String showAdminDashboard() {
        return "Admin";
    }

//	@GetMapping("/download")
//	public ResponseEntity<Resource> downloadFile(@RequestParam("fileName") String filename){
//		
//		try {
//			var fileToDownload = fileStorageService.getDownloadFile(filename);
//			return ResponseEntity.ok()
//				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
//				.contentLength(fileToDownload.length())
//				.contentType(MediaType.APPLICATION_OCTET_STREAM)
//				.body(new FileSystemResource(fileToDownload));
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			return ResponseEntity.notFound().build();
//		}
//		
//	}
	
	@GetMapping("/upload")
    public String showUploadForm() {
        return "upload";
    }
	
//	@GetMapping("/studypoint-students")
//	public String getAllStudents(Model model) {
//		
//		List<Student> students = adminRequestsService.findAllStudyPointStudents();
//		model.addAttribute("studentsList", students);
//		return "RegisteredUsers";
//	}
	
	@GetMapping("/studypoint/learners")
	@ResponseBody
	public List<Student> getAllStudents() {
		System.out.println("the getway stud being seen");

	     return adminRequestsService.findAllStudyPointStudents();
	}
	
	@GetMapping("/study/transactions")
	@ResponseBody
	public List<PaystackPayment> getAllStudentsPayments() {
		
		System.out.println("the getway being seen");
		return adminRequestsService.getAllPayments();
	}
	
	@GetMapping("/student-payments")
	public String getStudentByPayment(@RequestParam String email, Model model) {
		
		Optional<List<PaystackPayment>> studPayments = adminRequestsService.getStudentPaymentsByEmal(email);
		
		try {
			
			if(studPayments.isPresent()) {
			
				model.addAttribute("studentPayments", studPayments);
				return "StudentPayments";
			}
			
			else {
				
				model.addAttribute("studentPayments", List.of());
			}
		}
		
		catch(Exception e) {
			System.out.println(e);
		}	
		
		model.addAttribute("studentEmail", email);
	    return "StudentPayments";
	}
	
}
