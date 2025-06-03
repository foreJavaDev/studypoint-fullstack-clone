/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;
import java.util.Arrays;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.foreDev.it.StudyPointSchoolSystem.Models.Role;
import com.foreDev.it.StudyPointSchoolSystem.Models.StudentSignUp;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentRegRepo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentsRoleRepository;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.StudentsSignUpRepo;




@Service
public class StudentsSignUpService {

    @Autowired
    StudentsSignUpRepo studentsSignUpRepo;

    @Autowired
    StudentRegRepo studentRegRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private StudentsRoleRepository studRoleRepo;

    public ResponseEntity<String> SignUpImp(StudentSignUp studentSignUp) {

        String username = studentSignUp.getUsername();
        String password = studentSignUp.getPassword();
        String confirmPassword = studentSignUp.getConfirmPassword();

        // Check if passwords match
        if (!password.equals(confirmPassword)) {
            System.out.println("step 1: ");

            return new ResponseEntity<>("Passwords do not match", HttpStatus.BAD_REQUEST);
        }


        // Check if username is in pre-reserved usernames table
        if (!studentRegRepo.existsByUsername(username)) {
            System.out.println("step 2: ");

            return new ResponseEntity<>("Username not reserved. Please register first.", HttpStatus.FORBIDDEN);
        }


        // Check if username has already been signed up
        if (studentsSignUpRepo.existsByUsername(username)) {
            System.out.println("step 3: ");

            return new ResponseEntity<>("Username already signed up.", HttpStatus.CONFLICT);
        }

        // Encrypt password
        String encryptedPassword = passwordEncoder.encode(password);
        System.out.println("step 4: ");

        studentSignUp.setPassword(encryptedPassword);
        System.out.println("step 5: ");

        // Assign role
        Role role = studRoleRepo.findByName("ROLE_STUD");
        if (role == null) {
            System.out.println("step 6: ");

            role = checkRoleExist();
        }
        studentSignUp.setRoles(Arrays.asList(role));

        // Save student signup
        
        StudentSignUp savedUser = studentsSignUpRepo.save(studentSignUp);
        System.out.println("Saved user ID: " + savedUser.getId());


        return new ResponseEntity<>("Signup successful.", HttpStatus.CREATED);
    }

    private Role checkRoleExist() {
        Role role = new Role();
        System.out.println("step 8: ");

        role.setName("ROLE_STUD");
        System.out.println("step 9: ");

        return studRoleRepo.save(role);
    }
}


//@Service
//public class StudentsSignUpService {
//
//    private final StudentsSignUpRepo studentSignUpRepository;
//    private final StudentsRoleRepository roleRepository;
//
//    public StudentsSignUpService(StudentsSignUpRepo studentSignUpRepository, StudentsRoleRepository roleRepository) {
//        this.studentSignUpRepository = studentSignUpRepository;
//        this.roleRepository = roleRepository;
//    }
//
//    public ResponseEntity<String> SignUpImp(StudentSignUp studentSignUp) {
//        System.out.println("inside signup service");
//
//        // You can fetch a default STUD role
//        Role studentRole = roleRepository.findByName("ROLE_STUD");
//        if (studentRole == null) {
//            studentRole = new Role();
//            studentRole.setName("ROLE_STUD");
//            roleRepository.save(studentRole);
//        }
//
//        // assign role to student
//        List<Role> roles = new ArrayList<>();
//        roles.add(studentRole);
//        studentSignUp.setRoles(roles);
//
//        // Save student signup info to DB
//        studentSignUpRepository.save(studentSignUp);
//
//        System.out.println("saved signup data");
//        return new ResponseEntity<>("Account created successfully", HttpStatus.CREATED);
//    }
//}
