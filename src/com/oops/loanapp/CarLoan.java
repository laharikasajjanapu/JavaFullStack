package com.oops.loanapp;

public class CarLoan extends Loan {

    boolean licenceStatus;

    public static void main(String[] args) {

        CarLoan cl = new CarLoan();

        double salary = cl.getEmployeeSalary();
        int cibil = cl.getCibiliScore();


        if (salary > 300000 && cibil >= 300 && cibil <= 900) {

            System.out.println("\nLet's check more details");
            
         // Common verifications
            boolean aadhar = cl.isAadharValid();
            boolean pan = cl.isPanValid();
            boolean phone = cl.isPhoneValid();

            // Car loan verification
            cl.licenceStatus = cl.isDrivingLicenceValid();

            if (aadhar && pan && phone && cl.licenceStatus && cl.salaryStatus) {

                System.out.println(
                    "Congratulations! Your Car Loan got approved!"
                );

                System.out.println(
                    "Your Loan Rate of Interest is: " + cl.getROI() + "%"
                );
            }
            else {
                System.out.println("Car Loan verification failed");
            }
        }
        else {
            System.out.println("Car Loan got rejected");
        }
        
        cl.isSalaryEligible();
        cl.displayCarLoanDetails();
    }

    public void displayCarLoanDetails() {

        displayDetails();

        System.out.println("Driving Licence Verification : " + (licenceStatus ? "Valid" : "Invalid"));
    }
}