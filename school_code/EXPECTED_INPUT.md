# Expected Input and Validation

## Intended input (planned)

The project is intended to accept a non-negative whole-number vehicle count for each available route. Example routes A, B, C, and D are used in `app/tests/test-cases.md`; the current `Main` does not yet prompt for them. The final route count and prompt wording must be agreed by the team before implementation.

## Existing validation

- `TrafficData` rejects a blank route name and any negative vehicle count by throwing `IllegalArgumentException`.
- `TrafficData.setVehicleCount` also rejects negative values.
- `TrafficAnalyzer.classify` rejects negative counts.
- `RouteManager.findLeastCongestedRoute` rejects a null or empty route array.

## Input handling still to implement

Console handling for letters, blank input, and other non-integer text is not present in `Main`. A future input feature should explain the problem and allow a safe retry rather than terminating unexpectedly. Whether zero routes or a fixed number of routes are supported should be settled in the issue before implementation.

Counts are classified as 0–30 Low Traffic, 31–70 Moderate Traffic, and above 70 Heavy Traffic. Boundary values to check are 0, 30, 31, 70, and 71. Negative values must be rejected.
