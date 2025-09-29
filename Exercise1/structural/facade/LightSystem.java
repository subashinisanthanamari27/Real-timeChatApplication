package structural.facade;

import java.util.logging.Logger;

public class LightSystem {
    private static final Logger logger = Logger.getLogger(LightSystem.class.getName());

    public void turnOn() {
        logger.info("Lights turned ON");
    }

    public void turnOff() {
        logger.info("Lights turned OFF");
    }
}