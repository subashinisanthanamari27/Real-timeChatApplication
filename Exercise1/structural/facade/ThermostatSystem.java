package structural.facade;

import java.util.logging.Logger;

public class ThermostatSystem {
    private static final Logger logger = Logger.getLogger(ThermostatSystem.class.getName());

    public void setTemperature(int temp) {
        logger.info("Thermostat set to " + temp + "°C");
    }
}