/**
 * Represents a wearable device assigned to a patient.
 * It sends vital sign readings to the HospitalSystem.
 */
public class WearableDevice {
    private String deviceId;
    private Patient patient;

    public WearableDevice(String deviceId, Patient patient) {
        this.deviceId = deviceId;
        this.patient = patient;
    }

    public void sendVitalSigns(VitalSigns signs, HospitalSystem system) {
        system.receiveVitals(patient, signs);
    }
}
