package com.college.internshipmanagement.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

import com.college.internshipmanagement.model.Company;
import com.college.internshipmanagement.repository.CompanyRepository;

@Service
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company addCompany(Company company) {
        companyRepository.save(company);
        return company;
    }

    public ArrayList<Company> getAllCompanies() {
        return companyRepository.findAll();
    }

    public Company getCompanyById(int id) {
        return companyRepository.findById(id);
    }

    public Company getCompanyByEmail(String email) {
        return companyRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return companyRepository.existsByEmail(email);
    }

    public Company approveCompany(int id) {

        Company company = companyRepository.findById(id);

        if (company != null) {
            company.setApproved(true);
        }

        return company;
    }
}