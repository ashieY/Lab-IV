/**
 * Central system that receives vital signs, checks for abnormalities
 * and generates alerts if necessary.
 */
public class HospitalSystem {

    public void receiveVitals(Patient patient, VitalSigns signs) {
        System.out.println("Received vitals from " + patient.getName() + ": " + signs);

        // Check for abnormal values (simple thresholds)
        if (signs.getHeartRate() > 110) {
            sendAlert(new Alert(patient, "High heart rate detected!"));
        }
        if (signs.getSystolicBP() > 140 || signs.getDiastolicBP() > 90) {
            sendAlert(new Alert(patient, "High blood pressure detected!"));
        }
        if (signs.getTemperature() > 38.0) {
            sendAlert(new Alert(patient, "Fever detected!"));
        }
    }

    private void sendAlert(Alert alert) {
        System.out.println("ALERT GENERATED: " + alert);
    }
}
