package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foreDev.it.StudyPointSchoolSystem.Models.StudentSignUp;


public interface StudentsSignUpRepo extends JpaRepository<StudentSignUp, Long>{

	StudentSignUp findByUsername(String username);
	boolean existsByUsername(String username);

}
