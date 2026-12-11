package com.college.internshipmanagement.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.college.internshipmanagement.model.Company;

@Repository
public class CompanyRepository {

    private ArrayList<Company> companies = new ArrayList<>();

    public void save(Company company) {
        companies.add(company);
    }

    public ArrayList<Company> findAll() {
        return companies;
    }

    public Company findById(int id) {
        for (Company company : companies) {
            if (company.getId() == id) {
                return company;
            }
        }
        return null;
    }

    public Company findByEmail(String email) {
        for (Company company : companies) {
            if (company.getEmail().equalsIgnoreCase(email)) {
                return company;
            }
        }
        return null;
    }

    public boolean existsByEmail(String email) {
        for (Company company : companies) {
            if (company.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }
        return false;
    }
}