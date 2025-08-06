package main;

import com.hdfc.bank.models.*;

public class Main {
    public static void main(String[] args) {
        Loan loan1 = new HomeLoan(101, "Ravi", 1004000, "12 MG Road, Bangalore");
        Loan loan2 = new PersonalLoan(102, "Neha", 240000, "Medical Emergency");

        System.out.printf("Loan ID: %d | Customer: %s | Type: %s | EMI: %.1f%n",
                loan1.getLoanId(), loan1.getCustomerName(), loan1.getLoanType(), loan1.calculateEMI());

        System.out.printf("Loan ID: %d | Customer: %s | Type: %s | EMI: %.1f%n",
                loan2.getLoanId(), loan2.getCustomerName(), loan2.getLoanType(), loan2.calculateEMI());
    }
}
