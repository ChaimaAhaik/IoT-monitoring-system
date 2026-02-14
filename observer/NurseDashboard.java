package observer;

import core.Patient;
import java.time.LocalDateTime;

public class NurseDashboard implements AlertObserver {
    private String nurseName;
    public NurseDashboard(String nurseName) {
        this.nurseName = nurseName;
    }
    @Override
    public void notify(Patient patient, double value, String status, LocalDateTime date) {
        System.out.println("[Nurse Dashboard " + date + "] Patient : "  + patient.name() + " | Glucose :  " + value + " mg/dL | status : "  + status);
    }

    public String getNurseName() {
        return nurseName;
    }   
}