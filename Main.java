/**
 * Demonstrates object interactions in the RHMS.
 */
public class Main {
    public static void main(String[] args) {
        
        // Create system components
        HospitalSystem system = new HospitalSystem();
        Patient patient = new Patient("P001", "Ali Veli");
        Doctor doctor = new Doctor("D001", "Dr. Kaya");
        WearableDevice device = new WearableDevice("DEV-01", patient);

        // Send normal vital signs
        VitalSigns normal = new VitalSigns(75, 120, 80, 36.8);
        device.sendVitalSigns(normal, system);

        // Send abnormal vital signs (trigger alert)
        VitalSigns highBP = new VitalSigns(130, 160, 95, 39.2);
        device.sendVitalSigns(highBP, system);

        // Doctor reviews alerts manually (simulation)
        doctor.reviewAlert(new Alert(patient, "Follow-up check needed."));
    }
}
