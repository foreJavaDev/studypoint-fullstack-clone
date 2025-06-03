/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Models;

import java.math.BigDecimal;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * 
 */

@Entity
@Table(name = "PaymentDetails")
public class PaystackPayment {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String email;
	private BigDecimal amount;
	private String courseName;
	private String paymentReference;
	private String status;
	@Column(name = "jwt_token", length = 1000)
	private String jwtToken;
	// With getter and setter
	private String courseFolderPath;
	private String paymentUrl;  //The URL where the user is redirected to complete the payment. This URL is provided by Paystack in the response when a payment transaction is initialized.
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
//	@ManyToMany(fetch = FetchType.EAGER, cascade=CascadeType.PERSIST)
//	@JoinTable(
//			name= "PaymentDetails_TutorialVideo",
//			joinColumns= @JoinColumn(name= "Payment_Id", referencedColumnName= "ID"),
//			inverseJoinColumns = @JoinColumn(name= "Video_Id", referencedColumnName= "ID"))
//	private List<TutorialVideo> tutorialVideo = new ArrayList<>();

	
	
	public Long getId() {
		return id;
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public BigDecimal getAmount() {
		return amount;
	}

	public void setAmount(BigDecimal amount) {
		this.amount = amount;
	}

	
	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}

	public String getPaymentReference() {
		return paymentReference;
	}

	public void setPaymentReference(String paymentReference) {
		this.paymentReference = paymentReference;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentUrl() {
		return paymentUrl;
	}

	public void setPaymentUrl(String paymentUrl) {
		this.paymentUrl = paymentUrl;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public String getCourseFolderPath() {
		return courseFolderPath;
	}

	public void setCourseFolderPath(String courseFolderPath) {
		this.courseFolderPath = courseFolderPath;
	}

	
//	public List<TutorialVideo> getTutorialVideo() {
//		return tutorialVideo;
//	}
//
//	public void setTutorialVideo(List<TutorialVideo> tutorialVideo) {
//		this.tutorialVideo = tutorialVideo;
//	}

}
