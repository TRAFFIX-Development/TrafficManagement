# TRAFFIX - Project Overview

**Project Name:** TRAFFIX  
**Document Version:** 0.1  
**Project Status:** Active Development  
**Project Type:** Privacy-Focused Urban Mobility and Social Coordination Platform  
**Initial Focus:** Kolkata, West Bengal, India

---

## 1. Introduction

TRAFFIX is a privacy-focused urban mobility and social coordination platform designed to make location-based interaction more accessible, flexible, and user-controlled.

The project aims to combine geographic exploration, social connectivity, consent-based location sharing, and temporary group coordination within a single platform.

TRAFFIX places particular emphasis on user privacy, pseudonymous identities, data minimisation, and explicit consent.

The platform is being developed with a modular architecture that separates its user-facing application, privacy and security systems, social coordination features, and communication infrastructure.

## 2. Project Background

TRAFFIX originated as a Class XI Computer Science project.

The original implementation is a Java-based, rule-driven traffic management expert system developed using BlueJ.

Its initial functionality includes:

- Manual vehicle-count input.
- Traffic congestion classification.
- Comparison of traffic conditions across routes.
- Route recommendations based on reported vehicle counts.

The original implementation serves as the educational foundation of the project.

The expanded TRAFFIX vision introduces a broader application concept involving Android development, geographic interfaces, social coordination, and privacy-preserving communication.

The original Java implementation and its development history remain part of the project.

## 3. Vision

To develop a privacy-first platform for urban mobility and social coordination that gives users meaningful control over their identities, connections, and location information.

TRAFFIX aims to demonstrate that useful location-based social features do not require unrestricted access to personal information.

## 4. Core Objectives

The primary objectives are:

1. Develop an Android-based geographic interface initially focused on Kolkata.
2. Support pseudonymous user identities.
3. Enable users to establish and manage social connections.
4. Provide independently controlled location-sharing permissions.
5. Support temporary group coordination through MERIDIAN.
6. Design communication infrastructure with minimal access to sensitive information.
7. Enforce privacy and security requirements through AEGIS.
8. Prioritise local-first data handling and minimise unnecessary centralised storage.
9. Build a modular architecture that supports future expansion.

## 5. Core Features

### 5.1 Geographic Interface

The application will provide a map-based interface for exploring Kolkata.

Planned capabilities include:

- Map exploration.
- Geographic markers.
- Location visualisation.
- Route visualisation.
- Display of authorised friend locations.

### 5.2 Pseudonymous Identity

Users should be able to choose their own display usernames.

The platform will distinguish public-facing usernames from internal account identifiers and authentication credentials.

Real names should not be mandatory for ordinary public-facing profiles.

### 5.3 Social Connectivity

Users will be able to establish connections through a friend system.

Planned capabilities include:

- Friend requests.
- Accepting and rejecting requests.
- Friend-list management.
- Connection removal.
- Independent location-sharing permissions.

Being friends with someone must not automatically grant access to their location.

### 5.4 Consent-Based Location Sharing

Location sharing is designed around explicit user permission.

Users should independently control:

- Whether they send their location.
- Whether they receive another user's location.
- Who can receive their location.
- How long sharing remains active.
- When permission is revoked.

Location sharing should be disabled by default.

### 5.5 Party Mode - MERIDIAN

MERIDIAN is TRAFFIX's social coordination and Party Mode subsystem.

It is intended to support temporary group activities, including:

- Party creation.
- Invitations.
- Participant management.
- Host and participant roles.
- Shared destinations.
- Group coordination.
- Treasure-hunt activities.
- Temporary session management.

Party membership must not automatically enable location sharing.

### 5.6 Privacy and Trust - AEGIS

AEGIS is the cross-cutting privacy and security architecture of TRAFFIX.

It establishes requirements for:

- Authentication.
- Authorisation.
- Access control.
- Consent validation.
- Data protection.
- Secure communication.
- Permission revocation.
- Session expiry.
- Security testing.

AEGIS applies across the platform rather than operating as an independent social feature.

### 5.7 Communication Infrastructure

TRAFFIX requires communication infrastructure to support information exchange between users.

The intended design favours direct device communication where technically feasible, with authorised relay infrastructure as a fallback.

The relay should forward protected communication without requiring plaintext location information.

However, technical metadata may remain visible to infrastructure operators and must be minimised and documented.

The final infrastructure design and technology choices remain under development.

## 6. Architectural Components

| Component | Primary Responsibility |
|---|---|
| TRAFFIX Android Application | Main user interface and application functionality |
| AEGIS | Privacy, security, trust, and authorisation |
| MERIDIAN | Social coordination and Party Mode |
| Communication Infrastructure | Direct communication and relay fallback |
| Local Storage | Device-side application data and preferences |

Each component has a defined responsibility and must follow the system-wide privacy and security requirements.

## 7. Privacy Philosophy

Privacy is a foundational requirement of TRAFFIX.

The project follows these principles:

- Pseudonymous public-facing identities.
- Explicit consent for sensitive operations.
- Independent send and receive permissions.
- Revocable location sharing.
- Limited data retention.
- Local-first data handling where practical.
- Protected communication.
- Minimal infrastructure access to sensitive information.
- No unnecessary permanent centralised location history.

The platform should collect and retain only information required for its documented functionality.

## 8. Target Platform and Initial Scope

The expanded application is intended to target Android devices.

Kolkata is the initial geographic focus.

The project will prioritise a functional core system before expanding into additional cities, advanced coordination features, or larger infrastructure deployments.

## 9. Development Philosophy

TRAFFIX follows a modular and iterative development approach.

Development priorities include:

- Clear component responsibilities.
- Documented architectural decisions.
- Maintainable source code.
- Version-controlled development.
- Security-conscious implementation.
- Testing before feature integration.
- Transparent implementation status.
- Collaborative development and code review.

Features must not be described as implemented until they have been developed and verified.

## 10. Project Scope and Limitations

TRAFFIX is an evolving software project.

The expanded vision is not equivalent to the functionality of the original Java implementation.

The following capabilities remain subject to development and validation:

- Android application.
- Map integration.
- Account and identity management.
- Friend connectivity.
- Location-sharing system.
- Direct device communication.
- Relay infrastructure.
- MERIDIAN Party Mode.
- AEGIS security enforcement.

The platform must not claim guaranteed real-time delivery, universal direct connectivity, or complete anonymity.

Network metadata, device compromise, and operating-system permissions remain relevant limitations.

## 11. Future Direction

Potential future development includes:

- Geographic expansion beyond Kolkata.
- Improved route visualisation.
- Offline map support.
- More advanced group activities.
- Improved communication reliability.
- Expanded privacy controls.
- Additional security testing.
- Infrastructure optimisation.

All future development must remain consistent with the project's privacy-first principles.

## 12. Related Documentation

- `README.md` - Repository introduction and getting started.
- `docs/ARCHITECTURE.md` - Complete system architecture.
- `docs/ROADMAP.md` - Development milestones.
- `docs/TEAM_ROLES.md` - Team responsibilities.
- `docs/DECISIONS.md` - Architecture and technical decisions.
- `security/SECURITY_ARCHITECTURE.md` - AEGIS technical security architecture.
- `security/THREAT_MODEL.md` - Security threat assessment.
- `policies/PRIVACY_POLICY.md` - Privacy commitments.

---

**TRAFFIX Development Team**

*Privacy-first mobility and social coordination.*