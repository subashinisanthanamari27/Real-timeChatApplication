package creational.prototype;

import java.util.logging.Logger;

public class NPC implements NPCPrototype {
    private static final Logger logger = Logger.getLogger(NPC.class.getName());
    private String name;
    private String type;
    private int health;

    public NPC(String name, String type, int health) {
        this.name = name;
        this.type = type;
        this.health = health;
    }

    @Override
    public NPCPrototype cloneNPC() {
        try {
            return (NPCPrototype) super.clone();
        } catch (CloneNotSupportedException e) {
            logger.severe("Cloning not supported: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String toString() {
        return "NPC{" +
                "name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", health=" + health +
                '}';
    }
}