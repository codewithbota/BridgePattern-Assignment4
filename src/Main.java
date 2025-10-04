public class Main {
    public static void main(String[] args) {
        Device light = new Light(new VoiceAssistantControl());
        light.turnOn();
        light.turnOff();

        Device doorLock = new DoorLock(new MobileAppControl());
        doorLock.turnOn();
        doorLock.turnOff();

        Thermostat thermostat = new Thermostat(new RemoteControl());
        thermostat.turnOn();
        thermostat.setTemperature(22);
        thermostat.turnOff();
    }
}
