
package com.oops.loanapp;

public class PersonalLoan extends Loan {

    public static void main(String[] args) {

        PersonalLoan pl = new PersonalLoan();

        double salary = pl.getEmployeeSalary();
        int cibil = pl.getCibiliScore();

        

        if (salary > 1000000.00 && cibil >= 300 && cibil <= 900) {

            System.out.println("\nLet's check more details");
         // Collect common verification inputs
            boolean aadhar = pl.isAadharValid();
            boolean pan = pl.isPanValid();
            boolean phone = pl.isPhoneValid();

            // Personal loan verification
            boolean bankStatement = pl.isBankStatementValid();

            if (aadhar && pan && phone && bankStatement && pl.salaryStatus) {

                System.out.println(
                    "Congratulations! Your Personal Loan got approved!"
                );

                System.out.println(
                    "Your Loan Rate of Interest is: " + pl.getROI() + "%"
                );
            }
            else {
                System.out.println(
                    "Personal Loan verification failed. Please recheck."
                );
            }
        }
        else {
            System.out.println("Your Personal Loan got rejected");
        }
        pl.displayPersonalLoanDetails();
    }

    public void displayPersonalLoanDetails() {

        displayDetails();

        System.out.println("Bank Statement Verification            : " + (isBankStatementStatus ? "Valid" : "Invalid"));
    }
}
