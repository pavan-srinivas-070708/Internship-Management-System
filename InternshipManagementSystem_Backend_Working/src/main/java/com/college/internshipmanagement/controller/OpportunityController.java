package com.college.internshipmanagement.controller;

import java.util.ArrayList;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.internshipmanagement.dto.OpportunityRequest;
import com.college.internshipmanagement.model.Company;
import com.college.internshipmanagement.model.Internship;
import com.college.internshipmanagement.model.Opportunity;
import com.college.internshipmanagement.repository.CompanyRepository;
import com.college.internshipmanagement.service.OpportunityService;

@RestController
@RequestMapping("/api/opportunities")
@CrossOrigin(origins = "*")
public class OpportunityController {

    private final OpportunityService opportunityService;
    private final CompanyRepository companyRepository;

    public OpportunityController(OpportunityService opportunityService, CompanyRepository companyRepository) {
        this.opportunityService = opportunityService;
        this.companyRepository = companyRepository;
    }

    @PostMapping("/company/{companyId}")
    public ResponseEntity<?> addOpportunity(
            @PathVariable int companyId,
            @RequestBody OpportunityRequest request) {

        Company company = companyRepository.findById(companyId);
        if (company == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Company not found");
        }

        Internship opportunity = new Internship(
                0,
                request.getTitle(),
                company.getCompanyName(),
                request.getLocation(),
                request.getDescription(),
                request.getResponsibilities(),
                request.getSkills(),
                request.getMinimumCgpa(),
                request.getEligibleGraduationYear(),
                request.getDeadline(),
                request.getDuration(),
                request.getStipend()
        );

        opportunity.setCompanyId(companyId);
        return ResponseEntity.ok(opportunityService.addOpportunity(opportunity));
    }

    @GetMapping
    public ArrayList<Opportunity> getAllOpportunities() {
        return opportunityService.getAllOpportunities();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOpportunityById(@PathVariable int id) {
        Opportunity opportunity = opportunityService.getOpportunityById(id);
        if (opportunity == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Opportunity not found");
        }
        return ResponseEntity.ok(opportunity);
    }

    @GetMapping("/company/{companyId}")
    public ArrayList<Opportunity> getCompanyOpportunities(@PathVariable int companyId) {
        return opportunityService.getByCompanyId(companyId);
    }
}
