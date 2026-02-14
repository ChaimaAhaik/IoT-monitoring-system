package observer;

import core.MonitoringSystem;

public class DoctorAlert implements AlertObserver {
    private String doctorName;
    public DoctorAlert(String doctorName) {
        this.doctorName = doctorName;
    }
    // ANSI color codes
    private static final String RED = "\u001B[31m";
    private static final String YELLOW = "\u001B[33m";
    private static final String RESET = "\u001B[0m";

    @Override
    public void notify(core.Patient patient, double value, String status, java.time.LocalDateTime date) {
        if (!status.equals("Normal")) {
            String color = status.equals("HYPOGLYCEMIA") ? YELLOW : RED;
            System.out.println(color + "[DOCTOR ALERT " + date + "] Critical condition for patient : "  + patient.name() + " | Glucose :  " + value + " mg/dL | status : "  + status + RESET);
        }
    }

    public String getDoctorName() {
        return doctorName;
    }
}