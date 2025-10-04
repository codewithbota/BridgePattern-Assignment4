public abstract class Device {
    protected ControlMethod controlMethod;
    protected String name;

    public Device(String name, ControlMethod controlMethod) {
        this.name = name;
        this.controlMethod = controlMethod;
    }

    public abstract void turnOn();
    public abstract void turnOff();
}

