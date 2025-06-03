/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;


/**
 * 
 */


@Repository
public interface PaymentRepo extends JpaRepository<PaystackPayment, Long> {
    
    // Existing methods
    Optional<PaystackPayment> findByPaymentReference(String paymentReference);
    Optional<List<PaystackPayment>> findByEmail(String email);
    
    // New method for course access verification
    boolean existsByCourseNameAndStatusAndEmail(String courseName, String status, String email);
    
    // Optional: Additional useful queries
    List<PaystackPayment> findByCourseNameAndStatus(String courseName, String status);
    
    @Query("SELECT p FROM PaystackPayment p WHERE p.courseName = :courseName AND p.status = 'success' AND p.createdAt >= :date")
    List<PaystackPayment> findSuccessfulPaymentsAfterDate(
        @Param("courseName") String courseName,
        @Param("date") LocalDateTime date);
    
}