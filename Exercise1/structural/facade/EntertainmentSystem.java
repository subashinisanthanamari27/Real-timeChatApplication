package structural.facade;

import java.util.logging.Logger;

public class EntertainmentSystem {
    private static final Logger logger = Logger.getLogger(EntertainmentSystem.class.getName());

    public void playMusic() {
        logger.info("Music playing");
    }

    public void stopMusic() {
        logger.info("Music stopped");
    }
}