public class DoorLock extends Device {
    public DoorLock(ControlMethod controlMethod) {
        super("Door Lock", controlMethod);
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
