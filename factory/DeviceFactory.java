package factory;


import devices.Device;
import devices.GlucoseSensor;

public class DeviceFactory {

    private DeviceFactory() {
        // private constructor to prevent instantiation
    }

    public static GlucoseSensor createGlucoseSensor(double min, double max) {
        return new GlucoseSensor(min, max);
    }
}
