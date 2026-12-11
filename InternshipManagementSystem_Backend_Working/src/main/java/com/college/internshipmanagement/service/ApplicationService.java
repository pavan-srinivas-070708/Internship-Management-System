package com.college.internshipmanagement.service;

import java.time.LocalDate;
import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Application;
import com.college.internshipmanagement.model.Opportunity;
import com.college.internshipmanagement.model.Student;
import com.college.internshipmanagement.repository.ApplicationRepository;
import com.college.internshipmanagement.repository.OpportunityRepository;
import com.college.internshipmanagement.repository.StudentRepository;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final OpportunityRepository opportunityRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              StudentRepository studentRepository,
                              OpportunityRepository opportunityRepository) {
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.opportunityRepository = opportunityRepository;
    }

    public Application apply(int studentId, int opportunityId) {
        Student student = studentRepository.findById(studentId);
        Opportunity opportunity = opportunityRepository.findById(opportunityId);

        if (student == null) {
            throw new IllegalArgumentException("Student not found");
        }
        if (opportunity == null) {
            throw new IllegalArgumentException("Opportunity not found");
        }

        for (Application existing : applicationRepository.findByStudentId(studentId)) {
            if (existing.getOpportunityId() == opportunityId) {
                throw new IllegalArgumentException("You have already applied for this opportunity");
            }
        }

        if (!student.isEligible(opportunity)) {
            throw new IllegalArgumentException("You are not eligible for this opportunity");
        }

        if (opportunity.getDeadline() != null && !opportunity.getDeadline().isBlank()) {
            try {
                if (LocalDate.now().isAfter(LocalDate.parse(opportunity.getDeadline()))) {
                    throw new IllegalArgumentException("Application deadline has passed");
                }
            } catch (java.time.format.DateTimeParseException e) {
                throw new IllegalArgumentException("Invalid opportunity deadline");
            }
        }

        int id = applicationRepository.findAll().size() + 1;
        Application application = new Application(
                id,
                student.getId(),
                opportunity.getId(),
                student.getName(),
                opportunity.getTitle(),
                opportunity.getCompanyName(),
                LocalDate.now().toString()
        );

        applicationRepository.save(application);
        return application;
    }

    public ArrayList<Application> getApplicationsByStudent(int studentId) {
        return applicationRepository.findByStudentId(studentId);
    }

    public ArrayList<Application> getApplicationsByOpportunity(int opportunityId) {
        return applicationRepository.findByOpportunityId(opportunityId);
    }

    public ArrayList<Application> getApplicationsByCompany(int companyId) {
        ArrayList<Application> result = new ArrayList<>();

        for (Opportunity opportunity : opportunityRepository.findByCompanyId(companyId)) {
            result.addAll(applicationRepository.findByOpportunityId(opportunity.getId()));
        }

        return result;
    }

    public Application updateStatusByCompany(int applicationId,
                                             int companyId,
                                             String status,
                                             String remarks) {

        Application application = applicationRepository.findById(applicationId);

        if (application == null) {
            throw new IllegalArgumentException("Application not found");
        }

        Opportunity opportunity = opportunityRepository.findById(application.getOpportunityId());

        if (opportunity == null || opportunity.getCompanyId() != companyId) {
            throw new IllegalArgumentException("You are not allowed to manage this application");
        }

        if (!status.equalsIgnoreCase("Accepted") && !status.equalsIgnoreCase("Rejected")) {
            throw new IllegalArgumentException("Status must be Accepted or Rejected");
        }

        application.setStatus(status.substring(0, 1).toUpperCase() + status.substring(1).toLowerCase());
        application.setRemarks(remarks == null ? "" : remarks);

        return application;
    }
}
