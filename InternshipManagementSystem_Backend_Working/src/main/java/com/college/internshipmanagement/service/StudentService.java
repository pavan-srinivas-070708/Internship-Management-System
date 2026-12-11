package com.college.internshipmanagement.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Student;
import com.college.internshipmanagement.repository.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(Student student) {
        studentRepository.save(student);
        return student;
    }

    public ArrayList<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(int id) {
        return studentRepository.findById(id);
    }

    public Student getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return studentRepository.existsByEmail(email);
    }
}