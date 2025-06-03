package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.util.Collection;

import java.util.stream.Collectors;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.foreDev.it.StudyPointSchoolSystem.Models.Role;
import com.foreDev.it.StudyPointSchoolSystem.Models.StudentSignUp;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentsSignUpRepo;


@Service
public class CustomStudentDetailsService implements UserDetailsService {
	
	StudentsSignUpRepo studentSignUpRepo;
	
	

	public CustomStudentDetailsService(StudentsSignUpRepo studentSignUpRepo) {
		this.studentSignUpRepo = studentSignUpRepo;
	}


	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		    StudentSignUp studUsername = studentSignUpRepo.findByUsername(username);

	        if (studUsername != null) {
	            return new org.springframework.security.core
	            		.userdetails.User(
	            				studUsername.getUsername(),
	            				studUsername.getPassword(),
	            				mapRolesToAuthorities(studUsername.getRoles()));
	        }else{
	            throw new UsernameNotFoundException("Invalid username or password.");
	        }
	}
	
	
	private Collection < ? extends GrantedAuthority> mapRolesToAuthorities(Collection <Role> roles) {
        Collection < ? extends GrantedAuthority> mapRoles = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
        return mapRoles;
    }

}
