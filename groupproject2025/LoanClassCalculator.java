/**
 * Gabriel Cardenas, Evan Yango, Nayan Patel
 * Course: ADV Java (CSC 251)
 * Date: 04/27/2026
 *
 * This is an implementation of a loan calculator, which takes in loan amount, interest rate, time, and any extra
 * payment in order to calculate the monthly cost of a loan with no extra payment, first month only, and every month.
 */

package groupproject2025;
// LiveExample 10.1
import java.util.Scanner;

public class LoanClassCalculator {
  /** Main method */
  public static void main(String[] args) {
    // Create a Scanner
    Scanner input = new Scanner(System.in);

    // Enter yearly interest rate
    System.out.print(
      "Enter annual interest rate, for example, 8.25: ");
    double annualInterestRate = input.nextDouble();

    // Enter number of years
    System.out.print("Enter number of years as an integer: ");
    int numberOfYears = input.nextInt();

    // Enter loan amount
    System.out.print("Enter loan amount, for example, 120000.95: ");
    double loanAmount =  input.nextDouble();
    
    //11/9
    // Enter extra payment amount
    System.out.print("Enter extra payment amount, for example, 1000.00: ");
    double extraPaymentAmount =  input.nextDouble();

    // Create Loan object
    Loan loan =
      new Loan(annualInterestRate, numberOfYears, loanAmount);

    // Display loan date, monthly payment, and total payment, and total interest
    System.out.printf("The loan was created on %s%n" +
      "The monthly payment is %.2f%nThe total payment is %.2f%nThe total interest is %.2f%n%n",
      loan.getLoanDate().toString(),
      loan.getMonthlyPayment(), 
      loan.getTotalPayment(),
      loan.getTotalInterest());
    
    extraPayFirstMonth(loan, extraPaymentAmount);
    System.out.println();
    extraPayEveryMonth(loan, extraPaymentAmount);
  }
  
  /** Extra payment first month only */
  public static void extraPayFirstMonth(Loan l, double extraPay) {
	  System.out.printf("Extra payment only first month $%.2f%n", extraPay);
	  double myLoanAmount =l.getLoanAmount();
	  double myMonthlyInterestRate = l.getAnnualInterestRate()/1200;
	  double myMonthlyPayment = l.getMonthlyPayment();
	  int month= 0;
	  double interest = 0.0;
	  double principal = 0.0;
	  double totalInterest = 0.0;

	  while (myLoanAmount >= myMonthlyPayment) {
		  // to do A1 same as A2
		  interest = myLoanAmount * myMonthlyInterestRate;
		  principal = myMonthlyPayment - interest;
		  myLoanAmount = myLoanAmount - principal;
		  if (month == 0) myLoanAmount -= extraPay;
		  totalInterest += interest;
		  month++;
		  
	  }
	  if (myLoanAmount < myMonthlyPayment) {
		  // to do B1 same as B2
		  interest = myLoanAmount * myMonthlyInterestRate;
		  principal = myMonthlyPayment - interest;
		  myLoanAmount = myLoanAmount - principal;
		  totalInterest += interest;
		  month++;
	  }
	  double interestSaved = l.getTotalInterest() - totalInterest;
	  /*
	  System.out.println("total interest " + totalInterest);
	  System.out.println("interest saved " + interestSaved);
	  System.out.println("total month " + month);
	  */
	  System.out.printf("Total interest $%.2f%nTotal interest saved $%.2f%nTotal months %d %n",
			  totalInterest, interestSaved, month);	  
  }

  /** Extra payment every month */
  public static void extraPayEveryMonth(Loan l, double extraPay) {
	  System.out.printf("Extra payment every month $%.2f%n", extraPay);
	  double myLoanAmount =l.getLoanAmount();
	  double myMonthlyInterestRate = l.getAnnualInterestRate()/1200;
	  double myMonthlyPayment = l.getMonthlyPayment();
	  int month= 0;
	  double interest = 0.0;
	  double principal = 0.0;
	  double totalInterest = 0.0;
	  
	  while (myLoanAmount >= (myMonthlyPayment + extraPay)) {
		  // to do A2 same as A1
		  // caculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  // caculate the principal paid this month from myMonthlyPayment minus the new month's interest
		  // caculate the new myLoanAmount after minus this month's principal, then minus extra payment
		  // add the interest paid this month to totalInterest
		  // increment the month count
		  interest = myLoanAmount * myMonthlyInterestRate;
		  principal = myMonthlyPayment - interest;
		  myLoanAmount = myLoanAmount - principal - extraPay;
		  totalInterest += interest;
		  month++;
		  
	  }
	  while (myLoanAmount >= myMonthlyPayment) {
		  // to do B2 same as B1
		  // caculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  // caculate the principal paid this month from myMonthlyPayment minus the new month's interest
		  // caculate the new myLoanAmount after minus this month's principal
		  // add the interest paid this month to totalInterest
		  // increment the month count
		  interest = myLoanAmount * myMonthlyInterestRate;
		  principal = myMonthlyPayment - interest;
		  myLoanAmount = myLoanAmount - principal;
		  totalInterest += interest;
		  month++;
	  }
	  if (myLoanAmount < myMonthlyPayment) {
		  // to do
		  // caculate the new month's interest based on myLoanAmount and myMonthlyInterestRate
		  // add the interest paid this month to totalInterest
		  // increment the month count
		  interest = myLoanAmount * myMonthlyInterestRate;
		  totalInterest += interest;
		  month++;
	  }
	  double interestSaved = l.getTotalInterest() - totalInterest;
	  System.out.printf("Total interest $%.2f%nTotal interest saved $%.2f%nTotal months %d %n",
			  totalInterest, interestSaved, month);	  
  }
}
/*
Enter annual interest rate, for example, 8.25: 5.75
Enter number of years as an integer: 15
Enter loan amount, for example, 120000.95: 25000
The loan was created on Sat Oct 21 08:29:24 EDT 2023
The monthly payment is 207.60
The total payment is 37368.45
*/
/*
Enter annual interest rate, for example, 8.25: 5
Enter number of years as an integer: 4
Enter loan amount, for example, 120000.95: 20000
The loan was created on Sun Nov 09 13:57:33 EST 2025
The monthly payment is 460.59
The total payment is 22108.12
*/