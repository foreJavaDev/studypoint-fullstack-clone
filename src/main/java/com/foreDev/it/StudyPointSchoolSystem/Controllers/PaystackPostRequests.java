/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.PostMapping;

import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Services.CourseTutorials;
import com.foreDev.it.StudyPointSchoolSystem.Services.PaystackPaymentService;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
public class PaystackPostRequests {

    private final PaystackPaymentService paystackPaymentService;
    private final CourseTutorials courseTutorials;

    public PaystackPostRequests(PaystackPaymentService paystackPaymentService, 
                              CourseTutorials courseTutorials) {
        this.paystackPaymentService = paystackPaymentService;
        this.courseTutorials = courseTutorials;
    }

    @PostMapping("/initialize-payment")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> initializePayment(
            @RequestParam String courseName,
            @RequestParam String level,
            @RequestParam String email) throws java.io.IOException {
        

            
            try {
                // Initialize Paystack payment and save necessary details
                BigDecimal expectedAmount = courseTutorials.getCoursePrice(courseName, level);               
                PaystackPayment payment = paystackPaymentService.initializeTransaction(courseName, level, expectedAmount, email);
                String paymentUrl = payment.getPaymentUrl();
                
                // Perform a manual redirect to Paystack
                Map<String, Object> response = new HashMap<>();
                response.put("reference", payment.getPaymentReference());
                response.put("paymentUrl", paymentUrl);
                
                return ResponseEntity.ok(response);

            } catch (Exception e) {
                Map<String, Object> error = new HashMap<>();
                error.put("message", "Payment initialization failed: " + e.getMessage());
                return ResponseEntity.status(500).body(error);
            }

    }
    
}
            
