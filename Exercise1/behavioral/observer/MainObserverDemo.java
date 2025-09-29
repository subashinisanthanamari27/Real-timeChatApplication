package behavioral.observer;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainObserverDemo {
    private static final Logger logger = Logger.getLogger(MainObserverDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Stock stock = new Stock("INFY", 1500.0); // Example stock

        while (true) {
            System.out.println("\nStock Notification Menu");
            System.out.println("1. Add Mobile Observer");
            System.out.println("2. Add Email Observer");
            System.out.println("3. Remove Mobile Observer");
            System.out.println("4. Remove Email Observer");
            System.out.println("5. Update Stock Price");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter mobile number: ");
                    String phone = scanner.nextLine();
                    stock.addObserver(new MobileNotifier(phone));
                }
                case 2 -> {
                    System.out.print("Enter email: ");
                    String email = scanner.nextLine();
                    stock.addObserver(new EmailNotifier(email));
                }
                case 3 -> {
                    System.out.print("Enter mobile number to remove: ");
                    String phone = scanner.nextLine();
                    stock.removeObserver(new MobileNotifier(phone)); // simple example
                }
                case 4 -> {
                    System.out.print("Enter email to remove: ");
                    String email = scanner.nextLine();
                    stock.removeObserver(new EmailNotifier(email)); // simple example
                }
                case 5 -> {
                    System.out.print("Enter new stock price: ");
                    double price;
                    try {
                        price = Double.parseDouble(scanner.nextLine());
                        stock.setPrice(price);
                    } catch (NumberFormatException e) {
                        logger.warning("Invalid price input.");
                    }
                }
                case 6 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> logger.warning("Invalid option. Try again.");
            }
        }
    }
}