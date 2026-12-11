package com.college.internshipmanagement.model;

public class Internship extends Opportunity {

    private String duration;
    private double stipend;

    public Internship() {
        super();
    }

    public Internship(int id,
                      String title,
                      String companyName,
                      String location,
                      String description,
                      String responsibilities,
                      String skills,
                      double minimumCgpa,
                      int eligibleGraduationYear,
                      String deadline,
                      String duration,
                      double stipend) {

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

        this.duration = duration;
        this.stipend = stipend;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public double getStipend() {
        return stipend;
    }

    public void setStipend(double stipend) {
        this.stipend = stipend;
    }

    @Override
    public String getOpportunityType() {
        return "INTERNSHIP";
    }

}