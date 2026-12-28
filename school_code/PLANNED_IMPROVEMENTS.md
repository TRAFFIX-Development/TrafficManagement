# Planned Improvements and Limitations

## Current limitations

- `app/src/Main.java` is a starter placeholder; it does not yet accept input or show route results.
- The project uses manually entered vehicle counts and fixed thresholds. It has no live traffic feed, GPS, maps, sensors, travel-time estimates, or navigation.
- The recommendation compares counts only. A lower count is not proof that a route is shorter, quicker, or safer.
- Input validation for console text and a repeat/update loop have not been implemented in `Main`.
- `app/tests/test-cases.md` contains manual expected cases, not an automated test suite or recorded run results.

## Possible improvements (proposed)

- Add clear prompts for a team-approved set of routes.
- Handle non-numeric input with a retry message and reject negative counts safely.
- Display count and traffic classification for every route.
- Explain the selected route and the existing first-route tie rule.
- Allow revised counts and recalculate the report.
- Expand manual boundary, invalid-input, tie, and update cases and record observed results.
- Improve console layout and make BlueJ demonstration steps easy to follow.

These are possible school-project improvements, not implemented features. Any future scope must remain understandable to Class XI contributors and be approved through an issue and reviewed PR. Live data, maps, and navigation would be outside the current classroom simulation unless the project scope is formally changed.
