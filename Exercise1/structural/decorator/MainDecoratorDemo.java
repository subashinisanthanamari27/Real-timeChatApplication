package structural.decorator;

import java.util.Scanner;
import java.util.logging.Logger;

public class MainDecoratorDemo {
    private static final Logger logger = Logger.getLogger(MainDecoratorDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        Text text = new PlainText(input);

        while (true) {
            System.out.println("\nText Formatting Menu");
            System.out.println("1. Bold");
            System.out.println("2. Italic");
            System.out.println("3. Underline");
            System.out.println("4. Show formatted text");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                logger.warning("Invalid input. Try again.");
                continue;
            }

            switch (choice) {
                case 1 -> text = new BoldDecorator(text);
                case 2 -> text = new ItalicDecorator(text);
                case 3 -> text = new UnderlineDecorator(text);
                case 4 -> System.out.println("Formatted Text: " + text.format());
                case 5 -> {
                    System.out.println("Exiting...");
                    scanner.close();
                    return;
                }
                default -> logger.warning("Invalid option. Try again.");
            }
        }
    }
}