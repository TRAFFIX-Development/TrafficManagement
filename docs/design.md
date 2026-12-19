# TRAFFIX — Initial Design Notes

## Purpose
A console-based Java expert system that classifies traffic conditions using vehicle counts and recommends a route with the lowest count.

## Proposed classes

### Main
Displays menus, accepts input, and coordinates the program.

### TrafficData
Stores a route identifier/name and its vehicle count.

### TrafficAnalyzer
Classifies a vehicle count as Low, Moderate, or Heavy using the assignment thresholds.

### RouteManager
Compares route counts and selects a route with the minimum count. The team must agree how ties are displayed.

## Agree on interfaces before implementation
- Will route data use an array or an ArrayList?
- Will traffic level be represented by a String or an enum?
- How will ties be displayed?
- How will updated counts be entered?

Keep the first version straightforward and compatible with the Class XI syllabus. No frameworks or external libraries are required.
