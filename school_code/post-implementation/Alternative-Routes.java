import java.util.Scanner;

public class TrafficExpertSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("ROAD TRAFFIC MANAGEMENT SYSTEM");
        System.out.println("------------------------------");

        System.out.print("Enter vehicles on Route A: ");
        int a = sc.nextInt();
        System.out.print("Enter vehicles on Route B: ");
        int b = sc.nextInt();
        System.out.print("Enter vehicles on Route C: ");
        int c = sc.nextInt();
        System.out.print("Enter vehicles on Route D: ");
        int d = sc.nextInt();

        System.out.println("\nTRAFFIC REPORT");
        System.out.println("Route A : " + getStatus(a));
        System.out.println("Route B : " + getStatus(b));
        System.out.println("Route C : " + getStatus(c));
        System.out.println("Route D : " + getStatus(d));

        // Alternative Routes Logic - Sorting
        int[] vehicles = {a, b, c, d};
        String[] names = {"Route A", "Route B", "Route C", "Route D"};

        for (int i = 0; i < 4; i++) {
            for (int j = i + 1; j < 4; j++) {
                if (vehicles[j] < vehicles[i]) {
                    int tempV = vehicles[i];
                    vehicles[i] = vehicles[j];
                    vehicles[j] = tempV;

                    String tempN = names[i];
                    names[i] = names[j];
                    names[j] = tempN;
                }
            }
        }

        System.out.println("\nRECOMMENDED ROUTE");
        System.out.println(names[0]);
        System.out.println("Number of vehicles: " + vehicles[0]);

        System.out.println("\nALL ROUTES - BEST TO WORST");
        System.out.println("1. Recommended: " + names[0] + " - " + vehicles[0] + " vehicles");
        System.out.println("2. Alternative: " + names[1] + " - " + vehicles[1] + " vehicles");
        System.out.println("3. Alternative 2: " + names[2] + " - " + vehicles[2] + " vehicles");
        System.out.println("4. Avoid: " + names[3] + " - " + vehicles[3] + " vehicles");

        sc.close();
    }

    static String getStatus(int v) {
        if (v <= 30) return "Low Traffic";
        else if (v <= 70) return "Moderate Traffic";
        else return "Heavy Traffic";
    }
}