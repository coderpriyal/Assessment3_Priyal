package com.hdfc.bank.models;

public class PersonalLoan extends Loan {
    private String purpose;

    public PersonalLoan(int loanId, String customerName, double loanAmount, String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose = purpose;
    }

    @Override
    public double calculateEMI() {
        return (loanAmount * 0.0935 * 5) / 100;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Loan Type: Personal Loan");
        System.out.println("Purpose: " + purpose);
    }

    public void applyInsurance() {
        System.out.println("Standard personal loan insurance applied.");
    }

    public void applyInsurance(boolean isPremium) {
        if (isPremium) {
            System.out.println("Premium personal loan insurance applied.");
        } else {
            System.out.println("Basic personal loan insurance applied.");
        }
    }

    public String getPurpose() {
        return purpose;
    }

    @Override
    public String getLoanType() {
        return "PersonalLoan";
    }
}
