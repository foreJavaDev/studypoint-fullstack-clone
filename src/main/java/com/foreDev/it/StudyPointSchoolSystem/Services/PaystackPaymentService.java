package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.foreDev.it.StudyPointSchoolSystem.DTOs.PaystackPojo;
import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.PaymentRepo;

@Service
public class PaystackPaymentService {

    private final RestTemplate restTemplate;
    private final PaystackPojo paystackPojo;
    private final PaymentRepo paymentRepo;
    private final JwtServiceCourses jwtService;

    public PaystackPaymentService(RestTemplate restTemplate, PaystackPojo paystackPojo,
                                   PaymentRepo paymentRepo, JwtServiceCourses jwtService) {
        this.restTemplate = restTemplate;
        this.paystackPojo = paystackPojo;
        this.paymentRepo = paymentRepo;
        this.jwtService = jwtService;
    }

    public PaystackPayment initializeTransaction(String courseName, String level,
                                                 BigDecimal amount, String email) throws RestClientException {
        System.out.println("Initializing transaction for email: " + email + ", course: " + courseName + ", level: " + level);
        
        String url = "https://api.paystack.co/transaction/initialize";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + paystackPojo.getSecretKey());
        headers.set("Content-Type", "application/json");

        Map<String, Object> bodyPayload = new HashMap<>();
        bodyPayload.put("email", email);
        bodyPayload.put("amount", amount.multiply(BigDecimal.valueOf(100)).intValue());
        bodyPayload.put("callback_url", "http://localhost:5113/verify-payment");
        bodyPayload.put("metadata", Map.of(
            "courseName", courseName,
            "level", level
        ));
        

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(bodyPayload, headers);

        ResponseEntity<Map> response = restTemplate.exchange(
                url, HttpMethod.POST, entity, Map.class);

        Map<String, Object> responseBody = response.getBody();
        System.out.println("Initialize response: " + responseBody);

        if (responseBody == null || !responseBody.containsKey("data")) {
            throw new IllegalStateException("Response body is null or missing data");
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> data = (Map<String, Object>) responseBody.get("data");

        PaystackPayment payment = new PaystackPayment();
        payment.setEmail(email);
        payment.setAmount(amount);
        payment.setCourseName(courseName);
        payment.setCourseFolderPath(level);
        payment.setPaymentReference((String) data.get("reference"));
        payment.setStatus("initialized");
        payment.setCreatedAt(LocalDateTime.now());
        payment.setUpdatedAt(LocalDateTime.now());
        payment.setPaymentUrl((String) data.get("authorization_url"));

        PaystackPayment saved = paymentRepo.save(payment);
        System.out.println("Saved initialized payment with reference: " + saved.getPaymentReference());

        return saved;
    }

    public PaystackPayment verifyTransaction(String paymentReference) throws RestClientException {
        System.out.println("Verifying transaction for reference: " + paymentReference);

        String url = "https://api.paystack.co/transaction/verify/" + paymentReference;

        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", "Bearer " + paystackPojo.getSecretKey());
        headers.set("Content-Type", "application/json");

        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);

        Map<String, Object> responseBody = response.getBody();
        System.out.println("Verify response: " + responseBody);

        if (responseBody == null || !responseBody.containsKey("data")) {
            throw new IllegalStateException("Response body is null or missing data");
        }

        @SuppressWarnings("unchecked")
        Map<String, Object> data = (Map<String, Object>) responseBody.get("data");

        PaystackPayment payment = paymentRepo.findByPaymentReference(paymentReference)
                .orElseThrow(() -> new IllegalStateException("Payment not found for reference: " + paymentReference));

        String status = (String) data.get("status");
        payment.setStatus(status);
        System.out.println("Payment status from verification: " + status);

        if ("success".equals(status)) {
            String jwtToken = jwtService.generateCourseToken(
                payment.getEmail(),
                payment.getCourseName(),
                payment.getCourseFolderPath()
            );
            payment.setJwtToken(jwtToken);
            System.out.println("Generated JWT Token: " + jwtToken);
        }

        payment.setUpdatedAt(LocalDateTime.now());
        PaystackPayment updated = paymentRepo.save(payment);
        System.out.println("Updated payment: " + updated.getPaymentReference() + ", status: " + updated.getStatus());

        return updated;
    }
    
    public List<PaystackPayment> getAllStudPayments(){
    	
    	return paymentRepo.findAll();
    }

//	public Object getPaidAmount(String courseName, String level) {
//		// TODO Auto-generated method stub
//		return paymentRepo.findByCourseNameAndLevel(courseName, level);
//	}
}




//package com.foreDev.it.StudyPointSchoolSystem.Services;
//
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.util.HashMap;
//import java.util.Map;
//import org.springframework.stereotype.Service;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.client.RestClientException;
//import org.springframework.web.client.RestTemplate;
//import com.foreDev.it.StudyPointSchoolSystem.DTOs.PaystackPojo;
//import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
//import com.foreDev.it.StudyPointSchoolSystem.Repositories.PaymentRepo;
//
//@Service
//public class PaystackPaymentService {
//
//    private final RestTemplate restTemplate;
//    private final PaystackPojo paystackPojo;
//    private final PaymentRepo paymentRepo; 
//    private final JwtServiceCourses jwtService;
//
//    public PaystackPaymentService(RestTemplate restTemplate, PaystackPojo paystackPojo, 
//                                PaymentRepo paymentRepo, JwtServiceCourses jwtService) {
//        this.restTemplate = restTemplate;
//        this.paystackPojo = paystackPojo;
//        this.paymentRepo = paymentRepo;
//        this.jwtService = jwtService;
//    }
//
//    public PaystackPayment initializeTransaction(String courseName, String level, 
//                                               BigDecimal amount, String email) throws RestClientException {
//        String url = "https://api.paystack.co/transaction/initialize";
//
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", "Bearer " + paystackPojo.getSecretKey());
//        headers.set("Content-Type", "application/json");
//
//        Map<String, Object> bodyPayload = new HashMap<>();
//        bodyPayload.put("email", email);
//        bodyPayload.put("amount", amount.multiply(BigDecimal.valueOf(100)).intValue());
//        bodyPayload.put("metadata", Map.of(
//            "courseName", courseName,
//            "level", level
//        ));
//
//        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(bodyPayload, headers);
//
//        ResponseEntity<Map> response = restTemplate.exchange(
//                url,
//                HttpMethod.POST,
//                entity,
//                Map.class
//        );
//
//        Map<String, Object> responseBody = response.getBody();
//
//        if (responseBody == null) {
//            throw new IllegalStateException("Response body is null");
//        }
//
//        @SuppressWarnings("unchecked")
//        Map<String, Object> data = (Map<String, Object>) responseBody.get("data");
//
//        if (data == null) {
//            throw new IllegalStateException("Data is null in the response");
//        }
//
//        PaystackPayment payment = new PaystackPayment();
//        payment.setEmail(email);
//        payment.setAmount(amount);
//        payment.setCourseName(courseName);
//        payment.setCourseFolderPath(level);
//        payment.setPaymentReference((String) data.get("reference"));
//        payment.setStatus("pending"); // Changed from "initialized" to "pending" for clarity
//        payment.setCreatedAt(LocalDateTime.now());
//        payment.setUpdatedAt(LocalDateTime.now());
//        payment.setPaymentUrl((String) data.get("authorization_url"));
//
//        return paymentRepo.save(payment); // Save as pending
//    }
//    
//    
//    public PaystackPayment verifyTransaction(String paymentReference) throws RestClientException {
//        String url = "https://api.paystack.co/transaction/verify/" + paymentReference;
//        HttpHeaders headers = new HttpHeaders();
//        headers.set("Authorization", "Bearer " + paystackPojo.getSecretKey());
//        headers.set("Content-Type", "application/json");
//
//        HttpEntity<Void> entity = new HttpEntity<>(headers);
//
//        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
//        Map responseBody = response.getBody();
//
//        if (responseBody == null) {
//            throw new IllegalStateException("Response body is null");
//        }
//
//        @SuppressWarnings("unchecked")
//        Map<String, Object> data = (Map<String, Object>) responseBody.get("data");
//
//        if (data == null) {
//            throw new IllegalStateException("Data is null in the response");
//        }
//
//        PaystackPayment payment = paymentRepo.findByPaymentReference(paymentReference)
//                .orElseThrow(() -> new IllegalStateException("Payment not found for reference: " + paymentReference));
//
//        String status = (String) data.get("status");
//        payment.setStatus(status);
//
//        if ("success".equals(status)) {
//            payment.setUpdatedAt(LocalDateTime.now()); // capture successful update time
//            String jwtToken = jwtService.generateCourseToken(
//                payment.getEmail(),
//                payment.getCourseName(),
//                payment.getCourseFolderPath()
//            );
//            payment.setJwtToken(jwtToken); // ✅ important to persist this field
//        }
//
//        payment.setUpdatedAt(LocalDateTime.now()); // ensure updatedAt is refreshed
//        return paymentRepo.save(payment); // ✅ ensure save() is always called to persist changes
//    }
//
//
//}