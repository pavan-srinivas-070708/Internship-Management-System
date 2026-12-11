package com.college.internshipmanagement.service;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Company;
import com.college.internshipmanagement.model.Student;
import com.college.internshipmanagement.repository.CompanyRepository;
import com.college.internshipmanagement.repository.StudentRepository;

@Service
public class AuthService {

    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;

    public AuthService(StudentRepository studentRepository, CompanyRepository companyRepository) {
        this.studentRepository = studentRepository;
        this.companyRepository = companyRepository;
    }

    public Student registerStudent(Student student) {
        if (studentRepository.existsByEmail(student.getEmail())) {
            return null;
        }
        student.setId(studentRepository.findAll().size() + 1);
        studentRepository.save(student);
        return student;
    }

    public Company registerCompany(Company company) {
        if (companyRepository.existsByEmail(company.getEmail())) {
            return null;
        }
        company.setId(companyRepository.findAll().size() + 1);
        companyRepository.save(company);
        return company;
    }

    public Object login(String email, String password, String role) {
        if (role == null) {
            return null;
        }

        if (role.equalsIgnoreCase("STUDENT")) {
            Student student = studentRepository.findByEmail(email);
            if (student != null && student.getPassword().equals(password)) {
                return student;
            }
        }

        if (role.equalsIgnoreCase("COMPANY")) {
            Company company = companyRepository.findByEmail(email);
            if (company != null && company.getPassword().equals(password)) {
                return company;
            }
        }

        return null;
    }
}
