public class TrafficClassifier {

    public static String classifyTrafficDensity(int vehicleCount) {

        if (vehicleCount < 0) {
            throw new IllegalArgumentException(
                "Vehicle count cannot be negative."
            );
        }

        if (vehicleCount <= 30) {
            return "Low Traffic";
        }
        else if (vehicleCount <= 70) {
            return "Moderate Traffic";
        }
        else {
            return "Heavy Traffic";
        }
    }
}