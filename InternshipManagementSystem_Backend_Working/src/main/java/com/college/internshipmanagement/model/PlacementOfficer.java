package com.college.internshipmanagement.model;

public class PlacementOfficer extends User {

    private String employeeId;
    private String department;

    public PlacementOfficer() {
        super();
    }

    public PlacementOfficer(int id,
                            String name,
                            String email,
                            String phone,
                            String password,
                            String employeeId,
                            String department) {

        super(id, name, email, phone, password);

        this.employeeId = employeeId;
        this.department = department;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    @Override
    public String getRole() {
        return "PLACEMENT_OFFICER";
    }

}