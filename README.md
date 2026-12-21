# TRAFFIX
### Privacy-First Urban Mobility & Social Coordination

**TRAFFIX** is an evolving software project that aims to combine urban mobility, geographic exploration, pseudonymous social connectivity, and consent-based location sharing.

Initially developed as a Class XI Computer Science project, TRAFFIX is expanding beyond its original Java-based traffic management system into a modular, privacy-focused Android platform initially centred on Kolkata, India.

The project is built around a central principle: **users should remain in control of their identity, connections, and location information.**

---

## Project Status

| Project Detail | Information |
|---|---|
| Project | TRAFFIX |
| Development | Active |
| Original implementation | Java |
| Original IDE | BlueJ |
| Expanded platform | Android |
| Initial geographic focus | Kolkata, India |
| Architecture | Modular, privacy-first |
| Repository | [TRAFFIX-Development/TrafficManagement](https://github.com/TRAFFIX-Development/TrafficManagement) |

> **Development status:** The existing Java project is the current educational foundation. The expanded Android platform and its associated systems are under planning and development. Features described as planned are not necessarily implemented.

---

## Project Vision

TRAFFIX aims to provide a platform where users can explore their surroundings, connect with friends, share location information with explicit consent, and coordinate temporary group activities.

The expanded platform is intended to include:

- An interactive map initially focused on Kolkata.
- Pseudonymous user profiles.
- Friend requests and social connectivity.
- Independently controlled location sharing.
- Temporary group coordination.
- Direct communication where technically feasible.
- Relay fallback when direct communication is unavailable.
- Privacy and security controls across the entire application.

The long-term objective is to develop a modular platform that prioritises user autonomy, local-first data handling, and transparent privacy practices.
| Team member | GitHub profile | Role |
|---|---|---|
| Hardik Basu | [@Hbasu5](https://github.com/Hbasu5) | Contributor · Maintainer · Organization Owner · Repository Admin |
| Rehan Mallick | [@R3y-Chan](https://github.com/R3y-Chan) | Contributor · Maintainer · Repository Admin |
| Ahir Saha | [@DarkXypher](https://github.com/DarkXypher)  | Contributor · Maintainer |
| Rudranil Nath | [@RNath](https://github.com/tapasinath88-design)  | Contributor · Maintainer |
| Ujan Saha | [@UjanSaha123](https://github.com/UjanSaha123)  | Contributor · Maintainer |

---

# 1. Project Evolution

TRAFFIX has two connected stages of development.

### Stage 1: Original Java Project

TRAFFIX originated as a Java-based, rule-driven expert system for a Class XI Computer Science project.

The original system uses manually entered vehicle counts to classify traffic conditions and recommend a route based on the lowest reported vehicle count.

Its educational objectives include:

- Applying predefined rules.
- Processing user-provided traffic information.
- Classifying congestion.
- Comparing multiple routes.
- Generating simple route recommendations.

**Technology:** Java and BlueJ.

### Stage 2: Expanded TRAFFIX Platform

The expanded vision introduces an Android-based mobility and social coordination platform.

It builds upon the project's original traffic-management identity while introducing geographic interfaces, social connectivity, consent-based location sharing, and temporary group coordination.

The expanded platform is being designed as a modular system rather than an extension of the original Java classes.

---

# 2. Original Traffic Management System

The current Java foundation uses predefined traffic classification rules.

## Traffic Classification

| Number of Vehicles | Traffic Condition |
|---:|---|
| 0–30 | Low |
| 31–70 | Moderate |
| Above 70 | Heavy |

These thresholds originate from the original school project brief.

## Example

| Route | Vehicle Count | Classification |
|---|---:|---|
| Route A | 85 | Heavy |
| Route B | 45 | Moderate |
| Route C | 20 | Low |
| Route D | 95 | Heavy |

**Recommended route:** Route C

**Reported vehicle count:** 20

The recommendation is based on the lowest manually reported vehicle count.

### Important Limitations

The original Java implementation:

- Uses manually entered vehicle counts.
- Uses fixed traffic classification thresholds.
- Does not consume live traffic feeds.
- Does not use GPS or geographic maps.
- Does not use traffic sensors.
- Does not calculate journey-time estimates.
- Does not provide real-time navigation.

A lower vehicle count is a simplified selection indicator, not a guarantee of a faster journey.

---

# 3. Expanded Platform Architecture

TRAFFIX is designed around several independent components.

## AEGIS - Privacy & Trust Architecture

AEGIS is the cross-cutting privacy and security architecture responsible for establishing and enforcing security requirements throughout TRAFFIX.

Its responsibilities include:

- Authentication requirements.
- Access-control enforcement.
- Consent validation.
- Location-sharing permissions.
- Data protection.
- Secure communication requirements.
- Permission revocation.
- Session expiry.
- Security testing requirements.

AEGIS applies across the application and its subsystems.

It is not a separate social feature.

## MERIDIAN - Social Coordination & Party Systems

MERIDIAN is the subsystem responsible for temporary group coordination and Party Mode.

Planned capabilities include:

- Party creation.
- Invitations.
- Joining and leaving parties.
- Host and participant roles.
- Shared destinations.
- Group coordination.
- Treasure-hunt activities.
- Temporary session management.

Party membership does not automatically grant location-sharing permission.

Participants retain control over their own location permissions.

## Communication Infrastructure

TRAFFIX requires communication infrastructure to exchange information between users.

The intended approach is:

1. Prefer direct device-to-device communication where feasible.
2. Use authorised relay infrastructure when direct connectivity is unavailable or impractical.
3. Protect communication against interception and tampering.
4. Minimise the information accessible to relay infrastructure.

The relay should forward encrypted payloads without requiring plaintext location information.

However, network metadata such as IP addresses, connection timing, and traffic volume may remain visible.

**The final communication infrastructure design, protocols, and service name remain undecided.**

---

# 4. Core Features

The following describes the expanded platform's intended capabilities, not a claim that they are already operational.

| Feature | Description | Status |
|---|---|---|
| Kolkata Map | Geographic exploration and map interaction | Planned |
| Route Visualisation | Display geographic routes | Planned |
| Pseudonymous Identity | User-selected display usernames | Planned |
| Friends System | Friend requests and connection management | Planned |
| Location Sharing | Explicit, recipient-specific sharing | Planned |
| Permission Controls | Independent send and receive permissions | Planned |
| MERIDIAN | Temporary group coordination | Planned |
| Direct Communication | Device-to-device communication | Under investigation |
| Relay Fallback | Protected communication through infrastructure | Proposed |
| AEGIS | Privacy and security enforcement architecture | Design documented |

---

# 5. Privacy Philosophy

Privacy is a foundational requirement of TRAFFIX.

The platform is being designed around the following principles:

### Pseudonymous Identity

Users should be able to choose their own display usernames.

Public-facing usernames should remain separate from internal account identifiers and authentication credentials.

Real names should not be mandatory for ordinary public-facing profiles.

### Explicit Consent

Users independently control whether they send and receive location information.

Being friends with another user does not automatically grant location access.

### Revocable Location Sharing

Users should be able to:

- Select authorised recipients.
- Enable or disable outgoing sharing.
- Control incoming location visibility.
- Limit sharing duration.
- Revoke permissions.

### Local-First Data Handling

The architecture prioritises device-side data handling where practical.

Permanent centralised location history is not the default design.

### Minimal Infrastructure Access

Communication infrastructure should receive only the information required to perform its function.

Relay infrastructure should not require plaintext access to sensitive location information.

### Transparency

Privacy policies, data-handling rules, and security requirements are documented separately.

See the [`policies/`](policies/) and [`security/`](security/) directories.

---

# 6. Repository Structure

The repository contains the original Java project alongside documentation for the expanded platform.

The following tree describes the documented repository organisation. It is not a claim that the Android application or all planned infrastructure modules already exist.

```text
TrafficManagement/
│
├── .github/
│   └── PULL_REQUEST_TEMPLATE.md
│
├── docs/
│   ├── algorithm.md
│   ├── design.md
│   ├── PROJECT_OVERVIEW.md
│   ├── ARCHITECTURE.md
│   ├── ROADMAP.md
│   ├── TEAM_ROLES.md
│   └── DECISIONS.md
│
├── security/
│   ├── SECURITY_ARCHITECTURE.md
│   ├── THREAT_MODEL.md
│   ├── DATA_HANDLING.md
│   ├── INCIDENT_RESPONSE.md
│   └── INCIDENT_REPORT.md
│
├── policies/
│   ├── PRIVACY_POLICY.md
│   ├── LOCATION_SHARING_POLICY.md
│   ├── ACCESS_CONTROL.md
│   └── ACCEPTABLE_USE.md
│
├── app/
│   ├──src/
│   │  ├── Main.java
│   │  ├── TrafficData.java
│   │  ├── TrafficAnalyzer.java
│   │  └── RouteManager.java
│   │
│   └── tests/
│       └── test-cases.md
│
├── .gitignore  
├── CONTRIBUTING.md
├── LICENSE.md
├── README.md
└── SECURITY.md
```

The expanded Android application structure will be documented when its implementation and directory structure are established.

## Repository Directory Reference

| Path | Responsibility |
|---|---|
| `.github/` | GitHub templates and repository configuration |
| `docs/` | Project documentation and architectural decisions |
| `security/` | Internal security architecture, threat modelling, and incident procedures |
| `policies/` | Privacy, location-sharing, access-control, and acceptable-use policies |
| `src/` | Original Java application source code |
| `tests/` | Test cases and expected results |

## Original Java Source Files

| File | Responsibility |
|---|---|
| `Main.java` | Intended application entry point; currently a starter placeholder |
| `TrafficData.java` | Stores route names and vehicle counts |
| `TrafficAnalyzer.java` | Classifies traffic conditions |
| `RouteManager.java` | Compares route counts and identifies the least-congested route |

The current manual test cases are maintained in `tests/test-cases.md`. They are not yet an automated JUnit test suite.

## Important Root Files

| File | Responsibility |
|---|---|
| `README.md` | Project introduction and documentation index |
| `CONTRIBUTING.md` | Contribution and collaboration guidelines |
| `LICENSE.md` | Project licence |
| `SECURITY.md` | Public vulnerability-reporting policy |
| `.gitignore` | Files excluded from Git tracking |

---

# 7. Getting Started

## Original Java Project

The existing educational implementation uses Java and BlueJ.

### Requirements

- Java Development Kit (JDK).
- BlueJ IDE.
- Git (optional, for repository collaboration).

### Setup

1. Clone or download the repository.
2. Open the project in BlueJ.
3. Inspect the classes inside `src/`.
4. Compile the available Java classes.
5. Review the documented test cases in `tests/test-cases.md`.

```bash
git clone https://github.com/TRAFFIX-Development/TrafficManagement.git
```

**Note:** `Main.java` is currently documented as a starter placeholder. The complete application flow and user interaction are still under development.

The expanded Android application does not yet have a published setup or installation procedure.

---

# 8. Development Roadmap

Development is divided into phases to keep implementation manageable.

| Phase | Development Area | Status |
|---|---|---|
| 0 | Project foundation and documentation | In progress |
| 1 | Android application foundation | Planned |
| 2 | Map and geographic interface | Planned |
| 3 | Identity and social connectivity | Planned |
| 4 | AEGIS security integration | Design documented |
| 5 | Consent-based location sharing | Planned |
| 6 | Communication infrastructure | Under investigation |
| 7 | MERIDIAN Party Mode | Planned |
| 8 | Integration and quality assurance | Planned |
| 9 | Release preparation | Planned |

For detailed milestones and completion criteria, see [`docs/ROADMAP.md`](docs/ROADMAP.md).

---

# 9. Documentation

TRAFFIX maintains separate documentation for its architecture, development process, security requirements, and user policies.

### Project Documentation

- [Project Overview](docs/PROJECT_OVERVIEW.md)
- [System Architecture](docs/ARCHITECTURE.md)
- [Development Roadmap](docs/ROADMAP.md)
- [Team Roles](docs/TEAM_ROLES.md)
- [Architecture Decisions](docs/DECISIONS.md)
- [Original Algorithm](docs/algorithm.md)
- [Original Design Notes](docs/design.md)

### Security Documentation

- [Public Security Policy](SECURITY.md)
- [Security Architecture](security/SECURITY_ARCHITECTURE.md)
- [Threat Model](security/THREAT_MODEL.md)
- [Data Handling](security/DATA_HANDLING.md)
- [Incident Response](security/INCIDENT_RESPONSE.md)
- [Incident Report Template](security/INCIDENT_REPORT.md)

### Privacy and Usage Policies

- [Privacy Policy](policies/PRIVACY_POLICY.md)
- [Location Sharing Policy](policies/LOCATION_SHARING_POLICY.md)
- [Access Control](policies/ACCESS_CONTROL.md)
- [Acceptable Use](policies/ACCEPTABLE_USE.md)

### Contribution and Testing

- [Contribution Guidelines](CONTRIBUTING.md)
- [Manual Test Cases](tests/test-cases.md)

---

# 10. Contributing

Contributions are welcome from the TRAFFIX development team.

Before contributing:

1. Read [`CONTRIBUTING.md`](CONTRIBUTING.md).
2. Check existing issues and coordinate the task with the team.
3. Create a feature branch from the latest `main`.
4. Keep changes focused and relevant.
5. Test the changes before submitting.
6. Open a Pull Request for review.

Direct pushes to `main` are not part of the project's contribution workflow.

All contributors are expected to follow the project's security and privacy requirements.

For vulnerability reports, follow [`SECURITY.md`](SECURITY.md) rather than opening a public issue containing sensitive details.

---

# 11. Development Principles

TRAFFIX follows these development principles:

- Modular architecture.
- Clear separation of responsibilities.
- Privacy by design.
- Least-privilege access.
- Explicit and revocable consent.
- Local-first data handling.
- Secure communication.
- Maintainable code.
- Documented architectural decisions.
- Testing and review before integration.

No feature should be described as operational until it has been implemented and verified.

---

# 12. Limitations and Transparency

TRAFFIX is an actively evolving project.

The expanded platform is not yet a production-ready navigation or location-sharing service.

The project does not currently claim:

- Guaranteed real-time location delivery.
- Universal direct device connectivity.
- Complete anonymity.
- Zero collection of technical metadata.
- Fully implemented end-to-end encryption.
- A completed independent security audit.
- A production-ready Android application.

The documentation describes intended architecture and development requirements. Actual implementation status must be verified separately.

---

# 13. Project Team

TRAFFIX is developed collaboratively by the following contributors:

| Team Member | GitHub Profile | Repository Role |
|---|---|---|
| Hardik Basu | [@Hbasu5](https://github.com/Hbasu5) | Contributor · Maintainer · Organization Owner · Repository Admin |
| Rehan Mallick | [@R3y-Chan](https://github.com/R3y-Chan) | Contributor · Maintainer · Repository Admin |
| Ahir Saha | [@DarkXypher](https://github.com/DarkXypher) | Contributor · Maintainer |
| Rudranil Nath | [@tapasinath88-design](https://github.com/tapasinath88-design) | Contributor · Maintainer · GitHub access pending |
| Ujan Saha | [@UjanSaha123](https://github.com/UjanSaha123) | Contributor · Maintainer |

Module ownership and active responsibilities are maintained separately in [`docs/TEAM_ROLES.md`](docs/TEAM_ROLES.md).

---

# 14. Project Information

**Repository:** [TRAFFIX-Development/TrafficManagement](https://github.com/TRAFFIX-Development/TrafficManagement)

**Issues:** [Report a bug or propose a feature](https://github.com/TRAFFIX-Development/TrafficManagement/issues)

**Security:** See [`SECURITY.md`](SECURITY.md) for private vulnerability reporting.

**Licence:** See [`LICENSE.md`](LICENSE.md).

---

**TRAFFIX Development Team**

*Building a more privacy-conscious approach to urban mobility and social coordination.*