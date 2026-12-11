package com.college.internshipmanagement.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Application;
import com.college.internshipmanagement.model.Interview;
import com.college.internshipmanagement.model.Opportunity;
import com.college.internshipmanagement.model.Student;
import com.college.internshipmanagement.repository.ApplicationRepository;
import com.college.internshipmanagement.repository.InterviewRepository;
import com.college.internshipmanagement.repository.OpportunityRepository;
import com.college.internshipmanagement.repository.StudentRepository;

@Service
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final OpportunityRepository opportunityRepository;

    public InterviewService(
            InterviewRepository interviewRepository,
            ApplicationRepository applicationRepository,
            StudentRepository studentRepository,
            OpportunityRepository opportunityRepository) {

        this.interviewRepository = interviewRepository;
        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.opportunityRepository = opportunityRepository;
    }

    public Interview scheduleInterview(
            int applicationId,
            String interviewDate,
            String interviewTime,
            String mode,
            String interviewType,
            String meetingLink) {

        Application application =
                applicationRepository.findById(applicationId);

        if (application == null) {
            return null;
        }

        Student student =
                studentRepository.findById(application.getStudentId());

        Opportunity opportunity =
                opportunityRepository.findById(application.getOpportunityId());

        if (student == null || opportunity == null) {
            return null;
        }

        student.setPlacementStatus("Interview");
        application.setStatus("Shortlisted");

        int id = interviewRepository.findAll().size() + 1;

        Interview interview = new Interview(
                id,
                application.getId(),
                student.getId(),
                opportunity.getId(),
                student.getName(),
                opportunity.getCompanyName(),
                opportunity.getTitle(),
                interviewDate,
                interviewTime,
                mode,
                interviewType,
                meetingLink
        );

        interviewRepository.save(interview);

        return interview;
    }

    public ArrayList<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview getInterviewById(int id) {
        return interviewRepository.findById(id);
    }

    public ArrayList<Interview> getInterviewsByStudent(int studentId) {
        return interviewRepository.findByStudentId(studentId);
    }

    public ArrayList<Interview> getInterviewsByOpportunity(int opportunityId) {
        return interviewRepository.findByOpportunityId(opportunityId);
    }

    public Interview updateInterviewStatus(int id, String status) {

        Interview interview = interviewRepository.findById(id);

        if (interview != null) {
            interview.setStatus(status);
        }

        return interview;
    }
}