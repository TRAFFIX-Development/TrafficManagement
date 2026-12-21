# TRAFFIX System Architecture

**Project:** TRAFFIX  
**Document Version:** 0.1  
**Status:** Draft  
**Architecture Style:** Modular, Privacy-First, Local-First

---

## 1. Overview

TRAFFIX is a privacy-focused urban mobility and social coordination platform initially centred on Kolkata.

The system is designed to combine map-based exploration, pseudonymous social connections, consent-based location sharing, and temporary group coordination.

Its architecture is divided into independent components with clearly defined responsibilities.

The primary architectural components are:

- **TRAFFIX Android Application:** The main user-facing application.
- **AEGIS:** Cross-cutting privacy, security, and trust architecture.
- **MERIDIAN:** Social coordination and Party Mode subsystem.
- **Communication Infrastructure:** Direct communication and relay services.
- **Local Storage:** Device-side storage for application data and preferences.

The architecture is intended to minimise centralised access to sensitive user information.

## 2. Architectural Principles

TRAFFIX follows these principles:

1. Privacy by design.
2. User-controlled location sharing.
3. Pseudonymous public identities.
4. Modular component design.
5. Local-first data handling.
6. Explicit consent and revocable permissions.
7. Minimal infrastructure requirements.
8. Separation of authentication and authorisation.
9. Secure communication.
10. Transparent data handling.

## 3. High-Level Architecture

```mermaid
flowchart TD
    USER[User]
    APP[TRAFFIX Android Application]

    AEGIS[AEGIS - Privacy and Trust]
    MERIDIAN[MERIDIAN - Social Coordination]
    MAP[Map and Route Interface]
    SOCIAL[Friends and Identity]
    LOCATION[Location Sharing]
    STORAGE[Local Storage]

    COMM[Communication Layer]
    DIRECT[Direct Device Communication]
    RELAY[Relay Infrastructure]

    USER --> APP

    APP --> AEGIS
    APP --> MERIDIAN
    APP --> MAP
    APP --> SOCIAL
    APP --> LOCATION
    APP --> STORAGE

    MERIDIAN --> AEGIS
    LOCATION --> AEGIS
    SOCIAL --> AEGIS

    LOCATION --> COMM
    MERIDIAN --> COMM

    COMM --> DIRECT
    COMM --> RELAY
```

This is a conceptual architecture. It does not represent a completed implementation or prescribe a final network protocol.

## 4. Core Components

### 4.1 TRAFFIX Android Application

The Android application is the primary interface through which users interact with TRAFFIX.

Responsibilities:

- Display the Kolkata map.
- Display authorised location information.
- Manage user profiles and usernames.
- Manage friend requests and connections.
- Provide location-sharing controls.
- Display route information.
- Provide access to MERIDIAN.
- Communicate with the underlying infrastructure.
- Store appropriate application data locally.

The application must not bypass AEGIS permission requirements.

### 4.2 AEGIS - Privacy and Trust Architecture

AEGIS is responsible for security and privacy requirements across the system.

Responsibilities:

- Authentication requirements.
- Access-control rules.
- Consent validation.
- Location-sharing authorisation.
- Data-handling requirements.
- Session security requirements.
- Communication security requirements.
- Revocation and expiry rules.

AEGIS is not a separate social feature. It is a cross-cutting architectural layer.

### 4.3 MERIDIAN - Social Coordination

MERIDIAN manages temporary group activities and social coordination.

Responsibilities:

- Party creation.
- Party invitations.
- Joining and leaving parties.
- Host and participant roles.
- Shared destinations.
- Group coordination.
- Treasure-hunt activities.
- Session lifecycle management.

MERIDIAN must follow AEGIS rules.

Party membership must never automatically grant location-sharing permission.

### 4.4 Communication Infrastructure

The communication infrastructure enables information exchange between TRAFFIX users.

It is a separate component from MERIDIAN.

Its intended responsibilities include:

- Device discovery and connection coordination where required.
- Direct communication where feasible.
- Relay fallback when direct communication is unavailable.
- Forwarding