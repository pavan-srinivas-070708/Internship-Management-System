package com.college.internshipmanagement.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.college.internshipmanagement.model.Opportunity;

@Repository
public class OpportunityRepository {

    private final ArrayList<Opportunity> opportunities = new ArrayList<>();

    public void save(Opportunity opportunity) {
        opportunities.add(opportunity);
    }

    public ArrayList<Opportunity> findAll() {
        return opportunities;
    }

    public Opportunity findById(int id) {
        for (Opportunity opportunity : opportunities) {
            if (opportunity.getId() == id) {
                return opportunity;
            }
        }
        return null;
    }

    public ArrayList<Opportunity> findByCompanyId(int companyId) {
        ArrayList<Opportunity> result = new ArrayList<>();
        for (Opportunity opportunity : opportunities) {
            if (opportunity.getCompanyId() == companyId) {
                result.add(opportunity);
            }
        }
        return result;
    }
}
