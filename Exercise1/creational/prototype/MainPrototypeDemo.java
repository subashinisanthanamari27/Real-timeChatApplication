package creational.prototype;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class MainPrototypeDemo {
    private static final Logger logger = Logger.getLogger(MainPrototypeDemo.class.getName());

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<NPCPrototype> npcList = new ArrayList<>();

        System.out.print("Enter original NPC name: ");
        String name = scanner.nextLine();
        System.out.print("Enter NPC type: ");
        String type = scanner.nextLine();
        System.out.print("Enter NPC health: ");
        int health = Integer.parseInt(scanner.nextLine());

        NPCPrototype originalNPC = new NPC(name, type, health);
        npcList.add(originalNPC);

        while (true) {
            System.out.println("\nNPC Prototype Menu");
            System.out.println("1. Clone NPC");
            System.out.println("2. Show All NPCs");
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
                case 1 -> {
                    NPCPrototype clone = originalNPC.cloneNPC();
                    if (clone != null) {
                        npcList.add(clone);
                        logger.info("NPC cloned successfully!");
                    }
                }
                case 2 -> {
                    System.out.println("\nAll NPCs:");
                    int idx = 1;
                    for (NPCPrototype npc : npcList) {
                        System.out.println(idx++ + ". " + npc);
                    }
                }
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