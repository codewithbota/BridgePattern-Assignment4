public class MobileAppControl implements ControlMethod {
    @Override
    public void turnOn(String deviceName) {
        System.out.println("Mobile App: Turning on " + deviceName);
    }

    @Override
    public void turnOff(String deviceName) {
        System.out.println("Mobile App: Turning off " + deviceName);
    }

    @Override
    public void setTemperature(String deviceName, int temperature) {
        System.out.println("Mobile App: Setting " + deviceName + " temperature to " + temperature + "°C");
    }
}
