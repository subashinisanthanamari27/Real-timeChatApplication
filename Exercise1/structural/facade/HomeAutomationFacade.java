package structural.facade;

public class HomeAutomationFacade {
    private LightSystem lights;
    private SecuritySystem security;
    private ThermostatSystem thermostat;
    private EntertainmentSystem entertainment;

    public HomeAutomationFacade(LightSystem lights, SecuritySystem security,
                                ThermostatSystem thermostat, EntertainmentSystem entertainment) {
        this.lights = lights;
        this.security = security;
        this.thermostat = thermostat;
        this.entertainment = entertainment;
    }

    public void leaveHome() {
        lights.turnOff();
        security.arm();
        thermostat.setTemperature(18);
        entertainment.stopMusic();
    }

    public void arriveHome() {
        lights.turnOn();
        security.disarm();
        thermostat.setTemperature(24);
        entertainment.playMusic();
    }
}