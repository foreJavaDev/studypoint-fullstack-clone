/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.DTOs;



/**
 * 
 */

public class ShareStoryDTO {
	
    private String story;
    private String from;
    private String to;
//    private Student student;


    public ShareStoryDTO() {
//        this.student = student;
//        this.from = student.getEmail();
        this.to = "foredev.it@gmail.com";
    }

    // Getters and setters
    public String getStory() {
        return story;
    }

    public void setStory(String story) {
        this.story = story;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    
}
