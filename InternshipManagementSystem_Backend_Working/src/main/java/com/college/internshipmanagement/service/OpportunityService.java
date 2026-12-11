package com.college.internshipmanagement.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Opportunity;
import com.college.internshipmanagement.repository.OpportunityRepository;

@Service
public class OpportunityService {

    private final OpportunityRepository opportunityRepository;

    public OpportunityService(OpportunityRepository opportunityRepository) {
        this.opportunityRepository = opportunityRepository;
    }

    public Opportunity addOpportunity(Opportunity opportunity) {
        int nextId = opportunityRepository.findAll().size() + 1;
        opportunity.setId(nextId);
        opportunity.setApproved(true);
        opportunityRepository.save(opportunity);
        return opportunity;
    }

    public ArrayList<Opportunity> getAllOpportunities() {
        return opportunityRepository.findAll();
    }

    public Opportunity getOpportunityById(int id) {
        return opportunityRepository.findById(id);
    }

    public ArrayList<Opportunity> getByCompanyId(int companyId) {
        return opportunityRepository.findByCompanyId(companyId);
    }
}
