/**
 * Alert generated when a patient’s vital signs exceed safe limits.
 */
public class Alert {
    private Patient patient;
    private String message;

    public Alert(Patient patient, String message) {
        this.patient = patient;
        this.message = message;
    }

    public Patient getPatient() { return patient; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return "Alert for " + patient.getName() + ": " + message;
    }
}
