package com.college.internshipmanagement.model;

public class Application {

    private int id;
    private int studentId;
    private int opportunityId;
    private String studentName;
    private String opportunityTitle;
    private String companyName;
    private String applicationDate;
    private String status;
    private String remarks;

    public Application() {
    }

    public Application(int id,
                       int studentId,
                       int opportunityId,
                       String studentName,
                       String opportunityTitle,
                       String companyName,
                       String applicationDate) {

        this.id = id;
        this.studentId = studentId;
        this.opportunityId = opportunityId;
        this.studentName = studentName;
        this.opportunityTitle = opportunityTitle;
        this.companyName = companyName;
        this.applicationDate = applicationDate;
        this.status = "Applied";
        this.remarks = "";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getOpportunityId() {
        return opportunityId;
    }

    public void setOpportunityId(int opportunityId) {
        this.opportunityId = opportunityId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getOpportunityTitle() {
        return opportunityTitle;
    }

    public void setOpportunityTitle(String opportunityTitle) {
        this.opportunityTitle = opportunityTitle;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getApplicationDate() {
        return applicationDate;
    }

    public void setApplicationDate(String applicationDate) {
        this.applicationDate = applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}