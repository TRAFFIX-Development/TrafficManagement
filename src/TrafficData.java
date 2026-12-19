/**
 * Stores the information associated with one road route.
 */
public class TrafficData {
    private final String routeName;
    private int vehicleCount;

    public TrafficData(String routeName, int vehicleCount) {
        if (routeName == null || routeName.trim().isEmpty()) {
            throw new IllegalArgumentException("Route name cannot be empty.");
        }
        if (vehicleCount < 0) {
            throw new IllegalArgumentException("Vehicle count cannot be negative.");
        }
        this.routeName = routeName;
        this.vehicleCount = vehicleCount;
    }

    public String getRouteName() {
        return routeName;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }

    public void setVehicleCount(int vehicleCount) {
        if (vehicleCount < 0) {
            throw new IllegalArgumentException("Vehicle count cannot be negative.");
        }
        this.vehicleCount = vehicleCount;
    }
}
