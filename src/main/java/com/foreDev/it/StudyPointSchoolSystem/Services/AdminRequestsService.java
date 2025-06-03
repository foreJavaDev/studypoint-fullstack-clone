/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.PaymentRepo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentRegRepo;

/**
 * 
 */


@Service
public class AdminRequestsService {
	
	@Autowired
	StudentRegRepo studentRegRepo;
	
	@Autowired
	PaymentRepo paymentRepo;
	
	public List<Student> findAllStudyPointStudents() {
		// TODO Auto-generated method stub
		return studentRegRepo.findAll();
	}

	public List<PaystackPayment> getAllPayments() {
		// TODO Auto-generated method stub
		return paymentRepo.findAll();
	}


	public Optional<List<PaystackPayment>> getStudentPaymentsByEmal(String email) {
		// TODO Auto-generated method stub
		
		Optional<List<PaystackPayment>> obj = paymentRepo.findByEmail(email);
		return obj;

	}
	
}
