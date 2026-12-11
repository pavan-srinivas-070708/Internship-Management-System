package com.college.internshipmanagement.model;

import com.college.internshipmanagement.interfaces.Applicable;
import com.college.internshipmanagement.interfaces.InterviewEligible;

public class Student extends User
        implements Applicable, InterviewEligible {

    private String rollNumber;
    private String department;
    private double cgpa;
    private int graduationYear;
    private String skills;
    private String bio;
    private String placementStatus;

    public Student() {
        super();
        this.placementStatus = "Not Placed";
    }

    public Student(int id,
                   String name,
                   String email,
                   String phone,
                   String password,
                   String rollNumber,
                   String department,
                   double cgpa,
                   int graduationYear,
                   String skills,
                   String bio) {

        super(id, name, email, phone, password);

        this.rollNumber = rollNumber;
        this.department = department;
        this.cgpa = cgpa;
        this.graduationYear = graduationYear;
        this.skills = skills;
        this.bio = bio;
        this.placementStatus = "Not Placed";
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getCgpa() {
        return cgpa;
    }

    public void setCgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getPlacementStatus() {
        return placementStatus;
    }

    public void setPlacementStatus(String placementStatus) {
        this.placementStatus = placementStatus;
    }

    @Override
    public String getRole() {
        return "STUDENT";
    }

    // Applicable interface
    @Override
    public boolean isEligible(Opportunity opportunity) {

        if (opportunity == null) {
            return false;
        }

        boolean cgpaEligible =
                cgpa >= opportunity.getMinimumCgpa();

        boolean graduationEligible =
                graduationYear == opportunity.getEligibleGraduationYear();

        return cgpaEligible && graduationEligible;
    }

    // InterviewEligible interface
    @Override
    public boolean canAttendInterview() {

        return placementStatus.equalsIgnoreCase("Shortlisted")
                || placementStatus.equalsIgnoreCase("Interview");
    }
}