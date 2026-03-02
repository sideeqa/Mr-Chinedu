import java.util.Scanner;

public class CalculatingLoan{
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Enter loan amount: ");
        double loan = input.nextDouble();

        System.out.print("Enter number of years: ");
        int years = input.nextInt();

        int months = years * 12;

        double rate = 5.0;   

        while (rate <= 10.0) {

            double monthlyRate = rate / 100 / 12;

            double monthlyPayment = 
                loan * monthlyRate /
                (1 - Math.pow(1 + monthlyRate, -months));

            double totalPayment = monthlyPayment * months;

            System.out.println("Interest Rate: " + rate + "%");
            System.out.println("Monthly Payment: " + 
                                String.format("%.2f", monthlyPayment));
            System.out.println("Total Payment: " + 
                                String.format("%.2f", totalPayment));
            System.out.println("---------------------------");

            rate = rate + 0.25;
        }

        
    }
}
