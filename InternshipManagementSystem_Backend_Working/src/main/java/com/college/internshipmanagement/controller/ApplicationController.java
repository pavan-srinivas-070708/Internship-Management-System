package com.college.internshipmanagement.controller;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.college.internshipmanagement.model.Application;
import com.college.internshipmanagement.service.ApplicationService;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping("/apply")
    public ResponseEntity<?> apply(@RequestParam int studentId,
                                   @RequestParam int opportunityId) {
        try {
            return ResponseEntity.ok(applicationService.apply(studentId, opportunityId));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/student/{studentId}")
    public ArrayList<Application> getApplicationsByStudent(@PathVariable int studentId) {
        return applicationService.getApplicationsByStudent(studentId);
    }

    @GetMapping("/opportunity/{opportunityId}")
    public ArrayList<Application> getApplicationsByOpportunity(@PathVariable int opportunityId) {
        return applicationService.getApplicationsByOpportunity(opportunityId);
    }

    @GetMapping("/company/{companyId}")
    public ArrayList<Application> getApplicationsByCompany(@PathVariable int companyId) {
        return applicationService.getApplicationsByCompany(companyId);
    }

    @PutMapping("/{applicationId}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable int applicationId,
            @RequestParam int companyId,
            @RequestParam String status,
            @RequestBody(required = false) String remarks) {
        try {
            return ResponseEntity.ok(
                    applicationService.updateStatusByCompany(
                            applicationId, companyId, status, remarks));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}
