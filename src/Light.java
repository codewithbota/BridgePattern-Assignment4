public class Light extends Device {
    public Light(ControlMethod controlMethod) {
        super("Light", controlMethod);
    }

    @Override
    public void turnOn() {
        controlMethod.turnOn(name);
    }

    @Override
    public void turnOff() {
        controlMethod.turnOff(name);
    }
}
