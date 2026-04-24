import java.util.Scanner;
import java.lang.Math;

public class Top {

    
    private static final Scanner input = new Scanner(System.in);
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int value = input.nextInt();
            input.nextLine(); // Consume the leftover newline
            return value;
        } catch (Exception e) {
            System.out.println("\nInvalid Input. Try again.");
            input.nextLine();
            return getIntInput(prompt);
        }
    }

    public static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            double value = input.nextDouble();
            input.nextLine(); // Consume the leftover newline
            return value;
        } catch (Exception e) {
            System.out.println("\nInvalid Input. Try again.");
            input.nextLine();
            return getDoubleInput(prompt);
        }
    }

    public static double calculateMonthlyPayment(double loanAmount, double monthyInterestRate, int years) {

        return (loanAmount * monthyInterestRate) / (1-1/Math.pow(1 + monthyInterestRate,12 * years));
    }
    public static void main(String[] args) {
        double loanAmount = getDoubleInput("Loan amount: ");
        double interestRate = getDoubleInput("(Annual) Interest rate: ");
        int years = getIntInput("Number of years: ");
        double extraPayment = getIntInput("Extra Payment: ");

        double amountToPay = calculateMonthlyPayment(loanAmount, interestRate / 1200, years);

        if (extraPayment == 0) {
                    System.out.println("$" + Math.round(amountToPay * 100.0) / 100.0);

        }
        System.out.println("$" + Math.round(amountToPay * 100.0) / 100.0);

    }
}
