# TRAFFIX
### Intelligent Road Traffic & Route Management System

**TRAFFIX** is a Java-based, rule-driven expert system being developed as a Class XI Computer Science project. It analyses manually entered vehicle counts across a set of routes, identifies congested roads, and recommends a route with the lowest reported traffic count.

**Project status:** In development  
**Language:** Java  
**Development environment:** BlueJ

---

## Overview

Traffic congestion can make route selection difficult. TRAFFIX demonstrates how a simple expert system can use predefined rules and user-provided information to support a routing decision.

The application is designed to:
- Accept the number of vehicles reported on each available route.
- Classify each route by traffic density.
- Identify routes experiencing heavy congestion.
- Suggest less-congested alternatives.
- Recommend the route with the lowest reported vehicle count.
- Accept updated traffic information and generate a fresh recommendation.

> **Project scope:** TRAFFIX is an educational simulation. It uses manually entered vehicle counts and predefined thresholds. It does not connect to live traffic feeds, GPS, maps, sensors, or real-time navigation services. A lower vehicle count is used as a simple routing indicator; it is not a measured journey-time or distance estimate.

## Traffic classification rules

The project brief defines the following thresholds:

| Number of vehicles | Traffic condition |
|---:|---|
| 0–30 | Low traffic |
| 31–70 | Moderate traffic |
| Above 70 | Heavy traffic |

These thresholds are applied consistently when analysing and reporting each route.

## How the system works

1. Display the available routes.
2. Accept the vehicle count for each route.
3. Classify each route as Low, Moderate, or Heavy.
4. Identify and report routes with heavy traffic.
5. Display available alternatives that are not heavily congested.
6. Find and display the route with the lowest reported vehicle count.
7. Ask whether the user wants to enter updated traffic information.
8. Repeat the analysis when updated information is provided.

## Example

Using the sample values from the project brief:

| Route | Vehicles entered | Traffic condition |
|---|---:|---|
| Route A | 85 | Heavy |
| Route B | 45 | Moderate |
| Route C | 20 | Low |
| Route D | 95 | Heavy |

**Recommended route:** Route C  
**Reported vehicle count:** 20

The recommendation is based on the lowest vehicle count among the entered routes.

## Project structure

```text
TrafficManagement/
├── .github/
│   └── PULL_REQUEST_TEMPLATE.md
├── docs/
│   ├── algorithm.md
│   └── design.md
├── src/
│   ├── Main.java
│   ├── TrafficData.java
│   ├── TrafficAnalyzer.java
│   └── RouteManager.java
├── tests/
│   └── test-cases.md
├── CONTRIBUTING.md
└── README.md
```

The Java classes are being developed as separate, focused components. The implementation will favour clear methods for input, traffic classification, reporting, route selection, and updated routing suggestions.

## Technology

- **Java** — application logic.
- **BlueJ** — school-project development environment.
- **Git and GitHub** — version control and team collaboration.

The project is designed around the Java standard library and does not require external services or paid APIs.

## Development and contribution

TRAFFIX is a collaborative four-member project. Contributions are coordinated through GitHub Issues, feature branches, and Pull Requests.

Before contributing:
1. Read [CONTRIBUTING.md](CONTRIBUTING.md).
2. Check the open [Issues](https://github.com/TRAFFIX-Development/TrafficManagement/issues) and agree on the task with the team.
3. Work on a dedicated branch.
4. Test the change and submit a Pull Request for review.

The `main` branch is protected; changes should be proposed through Pull Requests rather than pushed directly.

## Project documentation

- [Algorithm](docs/algorithm.md)
- [Design notes](docs/design.md)
- [Test cases](tests/test-cases.md)
- [Contribution guidelines](CONTRIBUTING.md)

---

**TRAFFIX Development**  
*Class XI Computer Science · Expert System for Road-Traffic Management*
