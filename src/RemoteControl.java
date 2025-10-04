public class RemoteControl implements ControlMethod {
    @Override
    public void turnOn(String deviceName) {
        System.out.println("Remote Control: Turning on " + deviceName);
    }

    @Override
    public void turnOff(String deviceName) {
        System.out.println("Remote Control: Turning off " + deviceName);
    }

    @Override
    public void setTemperature(String deviceName, int temperature) {
        System.out.println("Remote Control: Setting " + deviceName + " temperature to " + temperature + "°C");
    }
}
