package com.foreDev.it.StudyPointSchoolSystem.Models;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "tutorial_videos")
public class TutorialVideo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "file_path", nullable = false)
    private String filePath;

    @Column(name = "course_name", nullable = false)
    private String courseName;

    @Column(name = "location", nullable = false)  // This represents the level/folder
    private String location;

    @Column(name = "amount",  nullable = false)
    private BigDecimal amount;

    // Constructors, getters, and setters

    // Getters and setters for all fields
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal price) {
        this.amount = price;
    }
}


//	@ManyToMany(mappedBy="tutorialVideo")
//	private List<PaystackPayment> paystackPayment;
//

	//  Getters and Setters



//	public List<PaystackPayment> getPaystackPayment() {
//		return paystackPayment;
//	}
//	public void setPaystackPayment(List<PaystackPayment> paystackPayment) {
//		this.paystackPayment = paystackPayment;
//	}
//


