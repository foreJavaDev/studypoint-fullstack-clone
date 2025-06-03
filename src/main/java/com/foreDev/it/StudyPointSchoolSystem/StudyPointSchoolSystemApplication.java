package com.foreDev.it.StudyPointSchoolSystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class StudyPointSchoolSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(StudyPointSchoolSystemApplication.class, args);
	}

}
