public class Thermostat extends Device {
    private int temperature;

    public Thermostat(ControlMethod controlMethod) {
        super("Thermostat", controlMethod);
    }

    @Override
    public void turnOn() {
        controlMethod.turnOn(name);
    }

    @Override
    public void turnOff() {
        controlMethod.turnOff(name);
    }

    public void setTemperature(int temperature) {
        this.temperature = temperature;
        controlMethod.setTemperature(name, temperature);
    }
}
