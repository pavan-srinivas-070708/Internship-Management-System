package com.college.internshipmanagement.repository;

import java.util.ArrayList;

import org.springframework.stereotype.Repository;

import com.college.internshipmanagement.model.PlacementOfficer;

@Repository
public class PlacementOfficerRepository {

    private ArrayList<PlacementOfficer> officers = new ArrayList<>();

    public PlacementOfficerRepository() {
        PlacementOfficer officer = new PlacementOfficer(
                1,
                "Placement Officer",
                "placement@college.com",
                "9876543210",
                "1234",
                "PO001",
                "Placement Cell"
        );

        officers.add(officer);
    }

    public void save(PlacementOfficer officer) {
        officers.add(officer);
    }

    public ArrayList<PlacementOfficer> findAll() {
        return officers;
    }

    public PlacementOfficer findById(int id) {

        for (PlacementOfficer officer : officers) {
            if (officer.getId() == id) {
                return officer;
            }
        }

        return null;
    }

    public PlacementOfficer findByEmail(String email) {

        for (PlacementOfficer officer : officers) {
            if (officer.getEmail().equalsIgnoreCase(email)) {
                return officer;
            }
        }

        return null;
    }
}