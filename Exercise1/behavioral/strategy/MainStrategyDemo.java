package behavioral.strategy;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainStrategyDemo {
    private static final Logger logger = Logger.getLogger(MainStrategyDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PaymentProcessor processor = new PaymentProcessor();

        while (true) {
            System.out.println("\nPayment System Menu");
            System.out.println("1. Pay with Credit Card");
            System.out.println("2. Pay with Bitcoin");
            System.out.println("3. Pay with PayPal");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Invalid input. Please enter a number.");
                continue;
            }

            if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }

            System.out.print("Enter amount: ");
            double amount;
            try {
                amount = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Invalid amount. Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter card number: ");
                    String card = scanner.nextLine();
                    processor.setPaymentStrategy(new CreditCardPayment(card));
                }
                case 2 -> {
                    System.out.print("Enter Bitcoin wallet address: ");
                    String wallet = scanner.nextLine();
                    processor.setPaymentStrategy(new BitcoinPayment(wallet));
                }
                case 3 -> {
                    System.out.print("Enter PayPal email: ");
                    String email = scanner.nextLine();
                    processor.setPaymentStrategy(new PayPalPayment(email));
                }
                default -> {
                    logger.warning("Invalid option. Try again.");
                    continue;
                }
            }

            processor.processPayment(amount);
        }

        scanner.close();
    }
}