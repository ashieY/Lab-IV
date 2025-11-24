/**
 * Represents a set of vital signs measured by a wearable device.
 */
public class VitalSigns {
    private int heartRate;
    private int systolicBP;
    private int diastolicBP;
    private double temperature;

    public VitalSigns(int hr, int sys, int dia, double temp) {
        this.heartRate = hr;
        this.systolicBP = sys;
        this.diastolicBP = dia;
        this.temperature = temp;
    }

    public int getHeartRate() { return heartRate; }
    public int getSystolicBP() { return systolicBP; }
    public int getDiastolicBP() { return diastolicBP; }
    public double getTemperature() { return temperature; }

    @Override
    public String toString() {
        return "HR: " + heartRate + ", BP: " + systolicBP + "/" + diastolicBP + ", Temp: " + temperature;
    }
}
