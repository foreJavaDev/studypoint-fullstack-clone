/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.DTOs;

/**
 * 
 */
public class EmailsDTO {
	
	private String to;
	private String subject;
	private String message;
	private String firstName;
	
	
	public void setEmailDetails(String email, String firstName, String signUpWithPassword) {
		this.to = email;
		this.firstName = firstName;
		this.subject = "Approval for Registration";
		this.message = "Hello " + (firstName != null ? firstName : "") + ",\n\n" +
                "Congratulations, You have successfully registered to be a Student at StudyPoint.Tutorials.\n\n" +
                "Click the link below to Sign-Up your account:\n\n"
                + signUpWithPassword + "\n";
	}


	public String getTo() {
		return to;
	}


	public void setTo(String to) {
		this.to = to;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	public String getMessage() {
		return message;
	}


	public void setMessage(String message) {
		this.message = message;
	}


	public String getFirstName() {
		return firstName;
	}


	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

}
