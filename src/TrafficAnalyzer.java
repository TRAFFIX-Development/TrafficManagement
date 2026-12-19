/**
 * Classifies routes using the thresholds in the project brief:
 * 0-30: Low, 31-70: Moderate, above 70: Heavy.
 */
public class TrafficAnalyzer {

    public static String classify(int vehicleCount) {
        if (vehicleCount < 0) {
            throw new IllegalArgumentException("Vehicle count cannot be negative.");
        }

        if (vehicleCount <= 30) {
            return "Low Traffic";
        } else if (vehicleCount <= 70) {
            return "Moderate Traffic";
        } else {
            return "Heavy Traffic";
        }
    }
}
