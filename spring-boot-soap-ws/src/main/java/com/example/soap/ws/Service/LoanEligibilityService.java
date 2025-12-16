package com.example.soap.ws.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.soap.ws.loaneligibility.Acknowledgement;
import com.example.soap.ws.loaneligibility.CustomerRequest;

@Service
public class LoanEligibilityService {

    public Acknowledgement checkLoanEligibility(CustomerRequest request) {
        Acknowledgement acknowledgement = new Acknowledgement();
        List<String> mismatchCriteriaList = acknowledgement.getCriteriaMismatch();

        // Check age eligibility
        if (!(request.getAge() > 30 && request.getAge() <= 60)) {
            mismatchCriteriaList.add("Person age should be between 30 to 60");
        }

        // Check income eligibility
        if (!(request.getYearlyIncome() > 200000)) {
            mismatchCriteriaList.add("Minimum income should be more than 200000");
        }

        // Check CIBIL score
        if (!(request.getCibilScore() > 500)) {
            mismatchCriteriaList.add("Low CIBIL Score, please try after 6 months");
        }

        // Set acknowledgement based on eligibility
        if (mismatchCriteriaList.size() > 0) {
            acknowledgement.setApprovedAmount(0);
            acknowledgement.setIsEligible(false);
        } else {
            acknowledgement.setApprovedAmount(500000);
            acknowledgement.setIsEligible(true);
            mismatchCriteriaList.clear(); // Clear criteria as applicant is eligible
        }

        return acknowledgement;
    }
}
