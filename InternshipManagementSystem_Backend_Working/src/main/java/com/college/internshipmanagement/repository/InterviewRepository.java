package com.college.internshipmanagement.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.college.internshipmanagement.model.Interview;

@Repository
public class InterviewRepository {

    private ArrayList<Interview> interviews = new ArrayList<>();

    public void save(Interview interview) {
        interviews.add(interview);
    }

    public ArrayList<Interview> findAll() {
        return interviews;
    }

    public Interview findById(int id) {
        for (Interview interview : interviews) {
            if (interview.getId() == id) {
                return interview;
            }
        }
        return null;
    }

    public ArrayList<Interview> findByStudentId(int studentId) {

        ArrayList<Interview> result = new ArrayList<>();

        for (Interview interview : interviews) {
            if (interview.getStudentId() == studentId) {
                result.add(interview);
            }
        }

        return result;
    }

    public ArrayList<Interview> findByOpportunityId(int opportunityId) {

        ArrayList<Interview> result = new ArrayList<>();

        for (Interview interview : interviews) {
            if (interview.getOpportunityId() == opportunityId) {
                result.add(interview);
            }
        }

        return result;
    }
}