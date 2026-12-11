package com.college.internshipmanagement.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.college.internshipmanagement.model.Interview;
import com.college.internshipmanagement.service.InterviewService;

@RestController
@RequestMapping("/api/interviews")
@CrossOrigin(origins = "*")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping("/schedule")
    public Interview scheduleInterview(
            @RequestParam int applicationId,
            @RequestParam String interviewDate,
            @RequestParam String interviewTime,
            @RequestParam String mode,
            @RequestParam String interviewType,
            @RequestParam String meetingLink) {

        return interviewService.scheduleInterview(
                applicationId,
                interviewDate,
                interviewTime,
                mode,
                interviewType,
                meetingLink
        );
    }

    @GetMapping
    public ArrayList<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @GetMapping("/{id}")
    public Interview getInterviewById(@PathVariable int id) {
        return interviewService.getInterviewById(id);
    }

    @GetMapping("/student/{studentId}")
    public ArrayList<Interview> getInterviewsByStudent(
            @PathVariable int studentId) {

        return interviewService.getInterviewsByStudent(studentId);
    }

    @GetMapping("/opportunity/{opportunityId}")
    public ArrayList<Interview> getInterviewsByOpportunity(
            @PathVariable int opportunityId) {

        return interviewService.getInterviewsByOpportunity(opportunityId);
    }

    @PutMapping("/{id}/status")
    public Interview updateInterviewStatus(
            @PathVariable int id,
            @RequestParam String status) {

        return interviewService.updateInterviewStatus(id, status);
    }
}