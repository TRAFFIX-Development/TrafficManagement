# TRAFFIX — Algorithm

This document records the algorithm from the Class XI project brief.

1. Start the program.
2. Display the available routes.
3. Accept the number of vehicles on each route.
4. Classify each route:
   - 0–30 vehicles: Low traffic.
   - 31–70 vehicles: Moderate traffic.
   - Above 70 vehicles: Heavy traffic.
5. Identify the route having the lowest traffic density.
6. Recommend that route to the user.
7. Display the traffic condition of all routes.
8. Ask whether the user wants to check updated traffic conditions.
9. Stop the program.

## Input validation to consider
- Reject negative vehicle counts.
- Reject non-numeric input.
- Decide how to handle ties when routes share the lowest count.
- Confirm at least one route exists before recommending one.

## Scope
This is a classroom simulation based on manually entered vehicle counts and predefined thresholds. It does not use live traffic feeds, GPS, or map data.
