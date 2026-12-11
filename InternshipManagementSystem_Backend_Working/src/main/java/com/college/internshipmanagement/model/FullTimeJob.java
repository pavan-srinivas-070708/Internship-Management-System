package com.college.internshipmanagement.model;

public class FullTimeJob extends Opportunity {

    private double salary;
    private String jobRole;

    public FullTimeJob() {
        super();
    }

    public FullTimeJob(int id,
                       String title,
                       String companyName,
                       String location,
                       String description,
                       String responsibilities,
                       String skills,
                       double minimumCgpa,
                       int eligibleGraduationYear,
                       String deadline,
                       double salary,
                       String jobRole) {

        super(id,
              title,
              companyName,
              location,
              description,
              responsibilities,
              skills,
              minimumCgpa,
              eligibleGraduationYear,
              deadline);

        this.salary = salary;
        this.jobRole = jobRole;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getJobRole() {
        return jobRole;
    }

    public void setJobRole(String jobRole) {
        this.jobRole = jobRole;
    }

    @Override
    public String getOpportunityType() {
        return "FULL_TIME";
    }

}