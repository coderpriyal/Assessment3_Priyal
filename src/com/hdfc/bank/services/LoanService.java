package com.hdfc.bank.services;

import com.hdfc.bank.models.*;

public class LoanService {
    public static void printEMIDetails(Loan loan) {
        System.out.println("---- EMI Details ----");
        double emi = loan.calculateEMI();
        loan.printDetails();
        System.out.println("Calculated EMI: ₹" + emi);

        if (loan instanceof HomeLoan) {
            HomeLoan hl = (HomeLoan) loan;
            System.out.println("Property: " + hl.getPropertyAddress());
        } else if (loan instanceof PersonalLoan) {
            PersonalLoan pl = (PersonalLoan) loan;
            System.out.println("Purpose: " + pl.getPurpose());
        }

        System.out.println("---------------------\n");
    }
}
