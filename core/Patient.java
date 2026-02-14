package core;
import devices.Device;

public class Patient {

    private static int nextId = 1;

    private int id;
    private String name;
    private devices.Device sensor;

    public Patient(String name, devices.Device sensor)
    {
        // assign a unique ID to each patient
        this.id = nextId++;
        this.name = name;
        this.sensor = sensor;
    }

    public int getId() {

        return this.id;
    }

    public String name () {
        
        return this.name;
    }

    public devices.Device getSensor() {

        return this.sensor;
    }
}