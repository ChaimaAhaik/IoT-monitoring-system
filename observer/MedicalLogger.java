package observer;

import core.Patient;
import java.time.LocalDateTime;

public class MedicalLogger implements AlertObserver {
    @Override
    public void notify(Patient patient, double value, String status, LocalDateTime date) {
        System.out.println("[Medical Logger " + date + "] PatientID : "  + patient.getId() + " | Value: " + value + " | Status: " + status);
    }
}