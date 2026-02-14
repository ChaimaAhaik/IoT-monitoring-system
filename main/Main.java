package main;


import core.Patient;
import core.MonitoringSystem;
import devices.Device;
import factory.DeviceFactory;
import observer.AlertObserver;
import observer.DoctorAlert;
import observer.MedicalLogger;
import observer.NurseDashboard; 

public class Main {

    public static void main(String[] args) throws InterruptedException {

        MonitoringSystem monitoringSystem = MonitoringSystem.getInstance();
        // create observers
        AlertObserver doctor = new DoctorAlert("Dr. Nadyne");
        AlertObserver logger = new MedicalLogger();
        AlertObserver nurse = new NurseDashboard("Manal");

        monitoringSystem.addObserver(doctor);
        monitoringSystem.addObserver(logger);
        monitoringSystem.addObserver(nurse);

        monitoringSystem.addPatient(new Patient("Ali", DeviceFactory.createGlucoseSensor(70, 140)));
        monitoringSystem.addPatient(new Patient("Douae", DeviceFactory.createGlucoseSensor(70, 140)));
        monitoringSystem.addPatient(new Patient("Shaima", DeviceFactory.createGlucoseSensor(70, 140)));
    
        // monitoring
        // monitoringSystem.monitor(14400000); // monitor every 4 hours = 14400000 ms
        monitoringSystem.monitor(36000); 
    }
}