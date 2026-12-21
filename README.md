# TRAFFIX
### Intelligent Road Traffic & Urban Mobility Platform

**Understanding traffic. Connecting people. Rethinking urban mobility.**

TRAFFIX is an evolving software project that explores intelligent traffic management and urban mobility, beginning with a Java-based traffic analysis expert system and aiming towards a connected, privacy-conscious mobility platform for Kolkata, India.

The project combines software engineering, traffic analysis, route management, geospatial technology and collaborative development to explore how technology can make urban mobility more accessible and informed.

---

## 01. Vision

Our long-term vision is to develop TRAFFIX into a unified urban mobility platform that connects people, places and traffic information through an interactive digital environment.

Starting with a foundational traffic management system, TRAFFIX aims to expand into a location-aware platform featuring interactive mapping, social connectivity and collaborative location-based activities.

The project is being developed incrementally, with an emphasis on modular architecture, privacy, reliability and practical implementation.

## 02. Project Objectives

- Explore rule-based traffic analysis and route selection.
- Develop intelligent approaches to understanding urban traffic.
- Build an interactive digital representation of Kolkata.
- Enable users to connect with friends through a shared mapping experience.
- Explore consent-based location sharing.
- Introduce group-based location activities through Party Mode.
- Develop a modular and privacy-conscious application architecture.
- Investigate decentralised and host-coordinated communication models.

## 03. Development Stages

TRAFFIX is planned as an evolving project rather than a single fixed implementation.

| Stage | Description | Status |
|---|---|---|
| Foundation | Java traffic management expert system | In development |
| Analysis | Traffic classification and route comparison | Initial implementation |
| Mapping | Interactive Kolkata mapping experience | Planned |
| Social | Friends, matchmaking and location sharing | Planned |
| Party Mode | Host-coordinated group activities | Planned |
| Infrastructure | Nexus coordination and fallback architecture | Planned |

*Planned features are not necessarily implemented or available.*

---

## 04. Current Implementation

The current foundation is a Java-based, rule-driven expert system developed as a Class XI Computer Science project.

It analyses manually entered vehicle counts across multiple routes and recommends a route with the lowest reported vehicle count.

### Current capabilities

- Accept vehicle counts for multiple routes.
- Classify traffic density.
- Identify heavily congested routes.
- Compare available routes.
- Recommend the route with the lowest reported vehicle count.
- Recalculate recommendations using updated input.

### Traffic classification

The current classification thresholds are based on the school project brief.

| Vehicle count | Classification |
|---:|---|
| 0–30 | Low |
| 31–70 | Moderate |
| Above 70 | Heavy |

### Example

| Route | Vehicles | Classification |
|---|---:|---|
| Route A | 85 | Heavy |
| Route B | 45 | Moderate |
| Route C | 20 | Low |
| Route D | 95 | Heavy |

**Recommended route:** Route C

**Reported vehicle count:** 20

> **Current limitations:** The Java implementation uses manually entered traffic counts and fixed thresholds. It does not currently provide live traffic feeds, GPS tracking, real-time navigation or verified journey-time estimates. The lowest vehicle count is a simplified route-selection indicator, not a guarantee of the fastest journey.

---

## 05. Future Platform

The long-term TRAFFIX platform is envisioned around several interconnected components.

### Interactive Mapping

A digital map focused on Kolkata, providing a geographical foundation for future mobility features.

Proposed capabilities:
- Interactive map exploration.
- Location-based interfaces.
- Route visualisation.
- Geographical representation of relevant information.

### Social Connectivity

A social layer designed around user-controlled connections.

Proposed capabilities:
- Friends list.
- Friend discovery and matchmaking.
- Shared mapping experiences.
- Consent-based location visibility.

### Party Mode

A group-based experience where users can participate in shared location activities.

Proposed capabilities:
- Party creation and joining.
- Designated party host.
- Host-defined activity locations.
- Participant coordination.
- Session-based location sharing.

### Nexus Infrastructure

Nexus is the proposed supporting infrastructure for Party Mode.

Its intended responsibilities include:
- Party coordination.
- Session management.
- Communication fallback when the preferred connection is unavailable.

Nexus is intended to support Party Mode rather than become a mandatory central dependency for every application feature.

Its final architecture and trust boundaries remain subject to design and security review.

---

## 06. Technology Stack

The technology stack will evolve as TRAFFIX moves beyond its initial implementation.

| Area | Current / Intended Technology |
|---|---|
| Initial application | Java |
| Initial IDE | BlueJ |
| Version control | Git |
| Collaboration | GitHub |
| Future mobile platform | Android |
| Future mobile development | To be finalised |
| Mapping | To be evaluated |
| Networking | To be designed |
| Infrastructure | Nexus |
| Data storage | To be evaluated |

Technology choices for future components will be documented before implementation.

---

## 07. Repository Structure

```text
TrafficManagement/
│
├── .github/
│   └── PULL_REQUEST_TEMPLATE.md
│
├── docs/
│   ├── algorithm.md
│   └── design.md
│
├── src/
│   ├── Main.java
│   ├── TrafficData.java
│   ├── TrafficAnalyzer.java
│   └── RouteManager.java
│
├── tests/
│   └── test-cases.md
│
├── .gitignore
├── CONTRIBUTING.md
├── LICENSE.md
├── README.md
└── SECURITY.md
```

### Directory responsibilities

| Directory | Purpose |
|---|---|
| `.github/` | GitHub configuration and collaboration templates |
| `docs/` | Algorithms, architecture and technical documentation |
| `src/` | Java application source code |
| `tests/` | Test scenarios and expected results |

### Source components

| File | Responsibility |
|---|---|
| `Main.java` | Intended application entry point |
| `TrafficData.java` | Route and vehicle-count data |
| `TrafficAnalyzer.java` | Traffic density classification |
| `RouteManager.java` | Route comparison and selection |

The current `Main.java` is a starter placeholder. The complete interactive application flow remains under development.

---

## 08. Privacy & Security

Privacy and security are intended to be foundational design principles throughout TRAFFIX's development.

Our intended principles include:

- **User consent:** Location sharing should be explicitly enabled by the user.
- **Data minimisation:** Collect only information necessary for a feature.
- **Access control:** Restrict information to authorised users.
- **Secure communication:** Protect information exchanged between application components.
- **Transparency:** Clearly communicate data collection and usage.
- **User control:** Provide mechanisms to stop sharing and leave group sessions.
- **Limited retention:** Avoid unnecessary storage of location history.

Security requirements will evolve alongside the application architecture.

See [SECURITY.md](SECURITY.md) for vulnerability-reporting guidance.

---

## 09. Development & Collaboration

TRAFFIX is developed collaboratively through GitHub.

The project follows a branch-based development workflow.

### Contribution workflow

1. Clone the repository.
2. Synchronise with the latest `main`.
3. Create a feature branch.
4. Work on an assigned task.
5. Test and review your changes.
6. Commit and push your branch.
7. Open a Pull Request.
8. Request a teammate's review.
9. Merge after approval.

Direct commits to `main` are discouraged.

### Contributing without a personal laptop

Team members can participate through:
- GitHub Mobile and the GitHub web interface.
- GitHub Codespaces, subject to availability and usage limits.
- Shared development computers using individual GitHub accounts.

Read [CONTRIBUTING.md](CONTRIBUTING.md) before contributing.

---

## 10. Project Team

TRAFFIX is a collaborative student development project.

| Team member | GitHub | Project association |
|---|---|---|
| Hardik Basu | [@Hbasu5](https://github.com/Hbasu5) | Maintainer · Organization Owner · Repository Admin |
| Rachel | [@R3y-Chan](https://github.com/R3y-Chan) | Maintainer · Repository Admin |
| A*** S*** | [@DarkXypher](https://github.com/DarkXypher) | Maintainer |
| R | [@tapasinath88-design](https://github.com/tapasinath88-design) | Maintainer · GitHub access pending |
| Ujan Saha | [@UjanSaha123](https://github.com/UjanSaha123) | Maintainer |

Team responsibilities may evolve as the project expands.

See the repository's contributor history for GitHub contribution records.

---

## 11. Project Documentation

| Document | Description |
|---|---|
| [CONTRIBUTING.md](CONTRIBUTING.md) | Development and collaboration guidelines |
| [SECURITY.md](SECURITY.md) | Security reporting |
| [docs/algorithm.md](docs/algorithm.md) | Traffic analysis algorithm |
| [docs/design.md](docs/design.md) | Current system design |
| [tests/test-cases.md](tests/test-cases.md) | Manual test scenarios |
| [LICENSE.md](LICENSE.md) | Licensing information |

---

## 12. Current Status

**Project status: In Development**

TRAFFIX is currently being developed from its initial Java-based foundation.

The broader urban mobility platform remains a long-term development ambition. Its architecture, implementation and feature availability will be documented as individual components mature.

Contributions, technical discussions and constructive feedback are welcome.

---

## 13. Project Links

- **Repository:** [TRAFFIX Development](https://github.com/TRAFFIX-Development/TrafficManagement)
- **Issues:** [Report or discuss an issue](https://github.com/TRAFFIX-Development/TrafficManagement/issues)
- **Contributions:** [Contribution Guidelines](CONTRIBUTING.md)

---

**TRAFFIX Development**

*From traffic analysis to connected urban mobility.*

