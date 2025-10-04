public interface ControlMethod {
    void turnOn(String deviceName);
    void turnOff(String deviceName);
    void setTemperature(String deviceName, int temperature);
}
