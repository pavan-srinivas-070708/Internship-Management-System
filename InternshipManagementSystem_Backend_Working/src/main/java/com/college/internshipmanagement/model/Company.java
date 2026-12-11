package com.college.internshipmanagement.model;

public class Company extends User {

    private String companyName;
    private String website;
    private String description;
    private boolean approved;

    public Company() {
        super();
        this.approved = false;
    }

    public Company(int id,
                   String name,
                   String email,
                   String phone,
                   String password,
                   String companyName,
                   String website,
                   String description) {

        super(id, name, email, phone, password);

        this.companyName = companyName;
        this.website = website;
        this.description = description;
        this.approved = false;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    @Override
    public String getRole() {
        return "COMPANY";
    }
}