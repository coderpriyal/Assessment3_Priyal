package com.hdfc.bank.models;

public class HomeLoan extends Loan {
    private String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount, String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress = propertyAddress;
    }

    @Override
    public double calculateEMI() {
        return (loanAmount * 0.084 * 15) / 100;
    }

    @Override
    public void printDetails() {
        super.printDetails();
        System.out.println("Loan Type: Home Loan");
        System.out.println("Property Address: " + propertyAddress);
    }

    // Overloaded applyInsurance methods (still here if needed in future)
    public void applyInsurance() {
        System.out.println("Standard home loan insurance applied.");
    }

    public void applyInsurance(String insurer) {
        System.out.println("Home loan insured by: " + insurer);
    }

    public String getPropertyAddress() {
        return propertyAddress;
    }

    @Override
    public String getLoanType() {
        return "HomeLoan";
    }
}
