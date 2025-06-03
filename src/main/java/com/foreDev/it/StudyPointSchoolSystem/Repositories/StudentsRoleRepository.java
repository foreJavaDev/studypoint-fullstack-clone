package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foreDev.it.StudyPointSchoolSystem.Models.Role;

@Repository
public interface StudentsRoleRepository extends JpaRepository<Role, Long> {
	
    Role findByName(String name);


}
