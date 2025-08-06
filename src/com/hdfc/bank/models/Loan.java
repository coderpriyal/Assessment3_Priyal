package com.hdfc.bank.models;

public abstract class Loan {
    public static final String BANK_NAME = "HDFC Life";
    private final int loanId;
    protected String customerName;
    protected double loanAmount;

    public Loan(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        this.customerName = customerName;
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEMI();

    public void printDetails() {
        System.out.println("Loan ID: " + loanId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Loan Amount: ₹" + loanAmount);
        System.out.println("Bank: " + BANK_NAME);
    }

    @Override
    public String toString() {
        return "Loan [ID=" + loanId + ", Customer=" + customerName + ", Amount=₹" + loanAmount + "]";
    }

    public int getLoanId() {
        return loanId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public abstract String getLoanType();
}
