package com.college.internshipmanagement.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.college.internshipmanagement.model.Application;

@Repository
public class ApplicationRepository {

    private ArrayList<Application> applications = new ArrayList<>();

    public void save(Application application) {
        applications.add(application);
    }

    public ArrayList<Application> findAll() {
        return applications;
    }

    public Application findById(int id) {
        for (Application application : applications) {
            if (application.getId() == id) {
                return application;
            }
        }
        return null;
    }

    public ArrayList<Application> findByStudentId(int studentId) {

        ArrayList<Application> result = new ArrayList<>();

        for (Application application : applications) {
            if (application.getStudentId() == studentId) {
                result.add(application);
            }
        }

        return result;
    }

    public ArrayList<Application> findByOpportunityId(int opportunityId) {

        ArrayList<Application> result = new ArrayList<>();

        for (Application application : applications) {
            if (application.getOpportunityId() == opportunityId) {
                result.add(application);
            }
        }

        return result;
    }
}