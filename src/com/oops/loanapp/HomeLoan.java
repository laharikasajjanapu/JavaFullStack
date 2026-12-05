package com.oops.loanapp;

public class HomeLoan extends Loan {

    boolean propertyStatus;

    public static void main(String[] args) {

        HomeLoan hl = new HomeLoan();

        double salary = hl.getEmployeeSalary();
        int cibil = hl.getCibiliScore();

        if (salary > 500000 && cibil >= 300 && cibil <= 900) {

            System.out.println("\nLet's check more details");
            // Common verifications
            boolean aadhar = hl.isAadharValid();
            boolean pan = hl.isPanValid();
            boolean phone = hl.isPhoneValid();

            // Home loan verification
            hl.propertyStatus = hl.isPropertyDocumentsValid();

            if (aadhar && pan && phone && hl.propertyStatus) {

                System.out.println(
                    "Congratulations! Your Home Loan got approved!"
                );

                System.out.println(
                    "Your Loan Rate of Interest is: " + hl.getROI() + "%"
                );
            }
            else {
                System.out.println("Home Loan verification failed");
            }
        }
        else {
            System.out.println("Home Loan got rejected");
        }
        
        hl.isSalaryEligible();
        hl.displayHomeLoanDetails();
    }

    public void displayHomeLoanDetails() {

        displayDetails();

        System.out.println("Property Documents Verification : " + (propertyStatus ? "Valid" : "Invalid"));
    }
}