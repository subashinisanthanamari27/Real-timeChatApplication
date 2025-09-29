package creational.builder;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainBuilderDemo {
    private static final Logger logger = Logger.getLogger(MainBuilderDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Report Builder Menu");
        System.out.println("1. Full Report");
        System.out.println("2. Partial Report (Header + Body only)");
        System.out.print("Choose an option: ");

        int choice;
        try {
            choice = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            logger.warning("Invalid input. Defaulting to Full Report.");
            choice = 1;
        }

        CustomReportBuilder builder = new CustomReportBuilder();
        Director director = new Director(builder);

        if (choice == 1) {
            director.constructFullReport();
        } else {
            director.constructPartialReport();
        }

        Report report = builder.getReport();
        System.out.println("\nGenerated Report:\n");
        System.out.println(report);

        scanner.close();
    }
}