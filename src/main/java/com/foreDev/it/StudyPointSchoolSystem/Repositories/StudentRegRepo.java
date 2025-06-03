/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.foreDev.it.StudyPointSchoolSystem.Models.Student;

/**
 * 
 */
public interface StudentRegRepo extends JpaRepository<Student, Long> {

	boolean existsByEmail(String email);
	
    Optional<Student> findByEmail(String email);
    
    boolean existsByUsername(String username);

	Student findByUsername(String username);


}
