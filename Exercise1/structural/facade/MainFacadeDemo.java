package structural.facade;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainFacadeDemo {
    private static final Logger logger = Logger.getLogger(MainFacadeDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HomeAutomationFacade home = new HomeAutomationFacade(
                new LightSystem(),
                new SecuritySystem(),
                new ThermostatSystem(),
                new EntertainmentSystem()
        );

        while (true) {
            System.out.println("\nHome Automation Menu");
            System.out.println("1. Arrive Home");
            System.out.println("2. Leave Home");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1 -> home.arriveHome();
                case 2 -> home.leaveHome();
                case 3 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> logger.warning("Invalid option. Try again.");
            }
        }
    }
}