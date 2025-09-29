package structural.facade;

import java.util.logging.Logger;

public class SecuritySystem {
    private static final Logger logger = Logger.getLogger(SecuritySystem.class.getName());

    public void arm() {
        logger.info("Security system ARMED");
    }

    public void disarm() {
        logger.info("Security system DISARMED");
    }
}