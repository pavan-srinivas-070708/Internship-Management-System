package com.college.internshipmanagement.model;

public abstract class Opportunity {

    private int id;
    private int companyId;
    private String title;
    private String companyName;
    private String location;
    private String description;
    private String responsibilities;
    private String skills;
    private double minimumCgpa;
    private int eligibleGraduationYear;
    private String deadline;
    private boolean approved;

    public Opportunity() {
    }

    public Opportunity(int id,
                       String title,
                       String companyName,
                       String location,
                       String description,
                       String responsibilities,
                       String skills,
                       double minimumCgpa,
                       int eligibleGraduationYear,
                       String deadline) {

        this.id = id;
        this.title = title;
        this.companyName = companyName;
        this.location = location;
        this.description = description;
        this.responsibilities = responsibilities;
        this.skills = skills;
        this.minimumCgpa = minimumCgpa;
        this.eligibleGraduationYear = eligibleGraduationYear;
        this.deadline = deadline;
        this.approved = false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCompanyId() {
        return companyId;
    }

    public void setCompanyId(int companyId) {
        this.companyId = companyId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getResponsibilities() {
        return responsibilities;
    }

    public void setResponsibilities(String responsibilities) {
        this.responsibilities = responsibilities;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public double getMinimumCgpa() {
        return minimumCgpa;
    }

    public void setMinimumCgpa(double minimumCgpa) {
        this.minimumCgpa = minimumCgpa;
    }

    public int getEligibleGraduationYear() {
        return eligibleGraduationYear;
    }

    public void setEligibleGraduationYear(int eligibleGraduationYear) {
        this.eligibleGraduationYear = eligibleGraduationYear;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public abstract String getOpportunityType();

}