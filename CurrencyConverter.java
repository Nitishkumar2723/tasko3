import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Exchange rates (example values)
        double usdToEur = 0.92;
        double usdToInr = 83.10;
        double usdToGbp = 0.79;

        System.out.println("Currency Converter");
        System.out.println("1. USD to EUR");
        System.out.println("2. USD to INR");
        System.out.println("3. USD to GBP");
        System.out.print("Choose an option: ");

        int choice = sc.nextInt();

        System.out.print("Enter amount in USD: ");
        double amount = sc.nextDouble();

        double convertedAmount = 0;

        switch (choice) {
            case 1:
                convertedAmount = amount * usdToEur;
                System.out.println("EUR: " + convertedAmount);
                break;
            case 2:
                convertedAmount = amount * usdToInr;
                System.out.println("INR: " + convertedAmount);
                break;
            case 3:
                convertedAmount = amount * usdToGbp;
                System.out.println("GBP: " + convertedAmount);
                break;
            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
