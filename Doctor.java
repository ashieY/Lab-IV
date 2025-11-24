/**
 * Represents a doctor who receives alerts and reviews the patient’s condition.
 */
public class Doctor {
    private String id;
    private String name;

    public Doctor(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void reviewAlert(Alert alert) {
        System.out.println("Doctor " + name + " reviewing alert: " + alert.getMessage());
    }

    public String getName() { return name; }
}
