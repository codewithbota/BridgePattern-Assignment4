public class VoiceAssistantControl implements ControlMethod {
    @Override
    public void turnOn(String deviceName) {
        System.out.println("Voice Assistant: Turning on " + deviceName);
    }

    @Override
    public void turnOff(String deviceName) {
        System.out.println("Voice Assistant: Turning off " + deviceName);
    }

    @Override
    public void setTemperature(String deviceName, int temperature) {
        System.out.println("Voice Assistant: Setting " + deviceName + " temperature to " + temperature + "°C");
    }
}
