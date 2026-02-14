package observer;

import core.Patient;
import java.time.LocalDateTime;

public interface AlertObserver {

    void notify(Patient patient, double value, String status, LocalDateTime date);

}