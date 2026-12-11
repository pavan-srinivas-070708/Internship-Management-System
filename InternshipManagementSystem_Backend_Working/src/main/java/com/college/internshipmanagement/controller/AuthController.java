package com.college.internshipmanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.internshipmanagement.dto.CompanyRegisterRequest;
import com.college.internshipmanagement.dto.LoginRequest;
import com.college.internshipmanagement.dto.StudentRegisterRequest;
import com.college.internshipmanagement.model.Company;
import com.college.internshipmanagement.model.Student;
import com.college.internshipmanagement.service.AuthService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/student")
    public ResponseEntity<?> registerStudent(@RequestBody StudentRegisterRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setPhone(request.getPhone());
        student.setPassword(request.getPassword());
        student.setRollNumber(request.getRollNumber());
        student.setDepartment(request.getDepartment());
        student.setCgpa(request.getCgpa());
        student.setGraduationYear(request.getGraduationYear());
        student.setSkills(request.getSkills());
        student.setBio(request.getBio());

        Student result = authService.registerStudent(student);
        if (result == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/register/company")
    public ResponseEntity<?> registerCompany(@RequestBody CompanyRegisterRequest request) {
        Company company = new Company();
        company.setName(request.getName());
        company.setEmail(request.getEmail());
        company.setPhone(request.getPhone());
        company.setPassword(request.getPassword());
        company.setCompanyName(request.getCompanyName());
        company.setWebsite(request.getWebsite());
        company.setDescription(request.getDescription());
        company.setApproved(true);

        Company result = authService.registerCompany(company);
        if (result == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email already exists");
        }
        return ResponseEntity.ok(result);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        Object user = authService.login(request.getEmail(), request.getPassword(), request.getRole());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email, password or role");
        }
        return ResponseEntity.ok(user);
    }
}
