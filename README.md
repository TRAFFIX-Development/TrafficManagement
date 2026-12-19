# TRAFFIX
### Intelligent Road Traffic & Route Management System

TRAFFIX is a Java-based educational expert system for analysing vehicle counts on different roads, identifying congestion, and recommending a less-congested route.

> **Project scope:** This is a classroom simulation based on user-entered vehicle counts. It does not use live traffic feeds, GPS, maps, or real-world navigation data.

## Project objectives
- Accept vehicle counts for multiple routes.
- Classify each route as low, moderate, or heavy traffic.
- Identify congested routes.
- Recommend the route with the lowest traffic count.
- Allow users to enter updated counts and recalculate recommendations.

## Traffic classification
| Vehicles | Traffic level |
|---:|---|
| 0–30 | Low |
| 31–70 | Moderate |
| Above 70 | Heavy |

These thresholds follow the assignment brief and can be changed by the team if the teacher instructs otherwise.

## Planned Java structure
```
src/
  Main.java
  TrafficData.java
  TrafficAnalyzer.java
  RouteManager.java
docs/
  algorithm.md
  design.md
tests/
  test-cases.md
```

## Getting started
1. Install a JDK (Java Development Kit).
2. Clone this repository or download the source.
3. Compile the Java files from the project directory once implementation is added.
4. Run the `Main` class.

The project currently contains planning documentation and a starter structure; implementation will be added collaboratively.

## Team workflow
Read [CONTRIBUTING.md](CONTRIBUTING.md) before making changes. Work on a feature branch and submit a Pull Request rather than editing `main` directly.

## Academic context
Class XI Computer Science project — Expert System for Road-Traffic Management.
