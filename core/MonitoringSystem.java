package core;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;



import observer.AlertObserver;


public class MonitoringSystem {

    private static MonitoringSystem instance;

    private List<Patient> patients;
    private List<AlertObserver> observers;


    private MonitoringSystem() {
        patients = new ArrayList<>();
        observers = new ArrayList<>();
    }

    // global access point
    public static synchronized MonitoringSystem getInstance() {
        if (instance == null) {
            instance = new MonitoringSystem();
        }
        return instance;
    }

    // register patient
    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // register observer
    public void addObserver(AlertObserver observer) {
        observers.add(observer);
    }

    // notify all observers
    private void notifyObservers(Patient patient, double value, String status, LocalDateTime date) {
        for (AlertObserver observer : observers) {
            observer.notify(patient, value, status, date);
        }
    }

    // simulate monitoring
    public void monitor(long time) {

        while (true) {

            LocalDateTime now = LocalDateTime.now();
            System.out.println("\n=== Monitoring Cycle === " + now + " ===");
            for (Patient patient : patients) {

                double value = patient.getSensor().readValue();
                double min = patient.getSensor().getMin();
                double max = patient.getSensor().getMax();

                String status;

                if (value < min) status = "HYPOGLYCEMIA";
                else if (value > max) status = "HYPERGLYCEMIA";
                else status = "Normal";
                System.out.println();
                notifyObservers(patient, value, status, now);
            }
            try {
                Thread.sleep(time); // wait for 5 seconds before next cycle
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt(); // restore interrupted status
                break; // exit loop if interrupted
            }
        }
    }
}