/**
 * Finds the route(s) with the lowest entered vehicle count.
 */
public class RouteManager {

    /**
     * Returns the index of the route with the lowest vehicle count.
     * When counts are tied, the first route is returned.
     */
    public static int findLeastCongestedRoute(TrafficData[] routes) {
        if (routes == null || routes.length == 0) {
            throw new IllegalArgumentException("At least one route is required.");
        }

        int lowestIndex = 0;
        for (int i = 1; i < routes.length; i++) {
            if (routes[i].getVehicleCount() < routes[lowestIndex].getVehicleCount()) {
                lowestIndex = i;
            }
        }
        return lowestIndex;
    }
}
