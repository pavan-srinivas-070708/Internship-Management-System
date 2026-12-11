package com.college.internshipmanagement.interfaces;

import com.college.internshipmanagement.model.Opportunity;

public interface Applicable {

    boolean isEligible(Opportunity opportunity);

}