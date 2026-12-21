# TRAFFIX - Development Roadmap

**Project:** TRAFFIX  
**Document Version:** 0.1  
**Status:** Proposed  
**Maintained By:** TRAFFIX Development Team

---

## 1. Purpose

This document defines the proposed development roadmap for TRAFFIX.

It establishes development phases, milestones, dependencies, and completion criteria for evolving TRAFFIX from its original educational implementation into a privacy-focused urban mobility and social coordination platform.

The roadmap is iterative. Milestones may be revised as technical requirements, team capacity, and implementation experience evolve.

## 2. Development Strategy

TRAFFIX will follow a phased development approach.

The development process prioritises:

1. Preserving the original Java implementation.
2. Establishing a maintainable Android application foundation.
3. Building core identity and social functionality.
4. Implementing privacy and security controls.
5. Developing location-sharing capabilities.
6. Establishing communication infrastructure.
7. Integrating MERIDIAN Party Mode.
8. Testing, reviewing, and preparing for wider deployment.

Security and privacy requirements apply throughout every phase.

## 3. Development Phases

### Phase 0 - Project Foundation

**Objective:** Establish the project's documentation, repository structure, and development standards.

Tasks:

- Maintain the original Java implementation.
- Organise project documentation.
- Establish repository contribution guidelines.
- Define team responsibilities.
- Document architecture decisions.
- Establish security and privacy policies.
- Define development and testing standards.

**Completion criteria:**

- Core documentation exists.
- Repository structure is understandable.
- Team responsibilities are defined.
- Development workflow is documented.

### Phase 1 - Android Application Foundation

**Objective:** Establish the initial Android application.

Tasks:

- Create the Android project.
- Configure Gradle.
- Establish the package structure.
- Configure application permissions.
- Build the initial application interface.
- Establish navigation between application screens.
- Set up local storage.
- Establish a consistent UI design system.

**Completion criteria:**

- Application builds successfully.
- Application launches on a test device or emulator.
- Navigation works.
- Local application settings can be stored.
- Project structure supports modular development.

### Phase 2 - Map and Geographic Interface

**Objective:** Introduce the geographic foundation of TRAFFIX.

Tasks:

- Integrate a suitable map solution.
- Establish the initial Kolkata map interface.
- Display geographic markers.
- Implement map interaction.
- Explore route visualisation.
- Establish location permission handling.
- Handle unavailable location services.

**Completion criteria:**

- Map loads successfully.
- Users can interact with the map.
- Geographic markers can be displayed.
- Location access follows operating-system permissions.
- Location access is not silently enabled.

### Phase 3 - Identity and Social Connectivity

**Objective:** Establish user identity and social connections.

Tasks:

- Design the account model.
- Implement pseudonymous display usernames.
- Separate display usernames from internal account identifiers.
- Implement authentication.
- Develop friend requests.
- Implement accepting and rejecting requests.
- Implement friend-list management.
- Implement connection removal.

**Completion criteria:**

- Users can establish accounts.
- Users can select display usernames.
- Friend requests function correctly.
- Connections can be removed.
- Authentication and authorisation remain separate.

### Phase 4 - AEGIS Security Integration

**Objective:** Implement the foundational privacy and security controls.

Tasks:

- Implement authentication checks.
- Implement access-control enforcement.
- Establish permission validation.
- Implement consent-management logic.
- Establish permission revocation.
- Define session-expiry behaviour.
- Protect sensitive local information.
- Establish secure communication requirements.
- Test unauthorised access attempts.

**Completion criteria:**

- Protected operations require authorisation.
- Invalid permissions are rejected.
- Revoked permissions stop granting access.
- Sensitive information is handled according to documented policies.
- Security tests cover the critical permission flows.

### Phase 5 - Location-Sharing System

**Objective:** Enable consent-based location sharing between connected users.

Tasks:

- Implement independent send and receive permissions.
- Implement recipient selection.
- Implement time-limited sharing.
- Implement location-update handling.
- Integrate AEGIS permission checks.
- Implement immediate revocation.
- Handle stale and unavailable location updates.
- Establish temporary data-retention behaviour.

**Completion criteria:**

- Location sharing is disabled by default.
- Users control their own outgoing location permissions.
- Users control incoming location visibility.
- Sharing is limited to authorised recipients.
- Revocation and expiry are enforced.
- Unauthorised location requests are rejected.

### Phase 6 - Communication Infrastructure

**Objective:** Establish secure communication between TRAFFIX devices.

Tasks:

- Evaluate direct communication approaches.
- Evaluate signalling and connection-establishment requirements.
- Design relay fallback.
- Select communication protocols.
- Establish message authentication and encryption.
- Define relay metadata handling.
- Implement connection-failure handling.
- Test communication reliability.

**Completion criteria:**

- Protected messages can be exchanged.
- Direct communication works where supported.
- Relay fallback works where required.
- The relay does not require plaintext location information.
- Communication cannot bypass AEGIS permissions.
- Network failures do not silently weaken security.

### Phase 7 - MERIDIAN Party Mode

**Objective:** Develop temporary group coordination functionality.

Tasks:

- Implement party creation.
- Implement invitations.
- Implement joining and leaving parties.
- Establish host and participant roles.
- Implement shared destinations.
- Integrate authorised group location sharing.
- Implement session expiry.
- Implement party termination.
- Integrate communication infrastructure.

**Completion criteria:**

- Parties can be created and joined.
- Participants can leave sessions.
- Host permissions are restricted.
- Party membership does not automatically enable location sharing.
- Session permissions expire correctly.
- AEGIS rules remain enforced throughout the party lifecycle.

### Phase 8 - Integration and Quality Assurance

**Objective:** Verify that the system operates as an integrated application.

Tasks:

- Integrate application modules.
- Perform unit testing.
- Perform integration testing.
- Perform privacy testing.
- Perform security testing.
- Test network failures.
- Test permission revocation.
- Test expired sessions.
- Review local data handling.
- Address identified defects.

**Completion criteria:**

- Core application workflows function together.
- Critical security tests pass.
- Privacy requirements are verified.
- Known limitations are documented.
- Major defects are addressed or tracked.

### Phase 9 - Release Preparation

**Objective:** Prepare a stable release candidate.

Tasks:

- Review application permissions.
- Review third-party dependencies.
- Review security documentation.
- Review privacy disclosures.
- Verify release configuration.
- Remove development secrets and debug configuration.
- Prepare installation and usage documentation.
- Conduct final regression testing.

**Completion criteria:**

- Release candidate builds successfully.
- Required tests pass.
- Known issues are documented.
- Privacy and security disclosures reflect actual implementation.
- Release documentation is complete.

## 4. Phase Dependencies

The phases are not entirely independent.

```mermaid
flowchart TD
    P0[Phase 0: Project Foundation]
    P1[Phase 1: Android Foundation]
    P2[Phase 2: Map Interface]
    P3[Phase 3: Identity and Social]
    P4[Phase 4: AEGIS Security]
    P5[Phase 5: Location Sharing]
    P6[Phase 6: Communication]
    P7[Phase 7: MERIDIAN]
    P8[Phase 8: Integration and QA]
    P9[Phase 9: Release Preparation]

    P0 --> P1
    P1 --> P2
    P1 --> P3
    P3 --> P4
    P4 --> P5
    P5 --> P6
    P4 --> P7
    P6 --> P7
    P2 --> P8
    P5 --> P8
    P7 --> P8
    P8 --> P9
```

AEGIS requirements must be considered from the beginning, even though dedicated implementation work appears in Phase 4.

Security must not be postponed until the end of development.

## 5. Development Priorities

| Priority | Area | Reason |
|---|---|---|
| Critical | Application foundation | Required for all Android features |
| Critical | AEGIS | Protects sensitive operations |
| High | Identity and social | Establishes user connectivity |
| High | Map interface | Core application experience |
| High | Location sharing | Primary privacy-sensitive feature |
| High | Communication infrastructure | Enables device communication |
| High | MERIDIAN | Enables group coordination |
| Critical | Security and integration testing | Required before release |

## 6. Testing Strategy

Testing will be conducted throughout development.

### Unit Testing

Verify individual functions and components.

### Integration Testing

Verify communication between application modules.

### Privacy Testing

Verify consent, data minimisation, retention, and revocation requirements.

### Security Testing

Verify authentication, authorisation, secure communication, and failure handling.

### Compatibility Testing

Verify application behaviour across supported Android versions and devices.

### Reliability Testing

Verify behaviour during network disconnection, service failure, and interrupted sessions.

## 7. Scope Management

New features should be evaluated against:

- Their contribution to TRAFFIX's objectives.
- Implementation complexity.
- Privacy implications.
- Security implications.
- Dependencies on other components.
- Available development capacity.

Features that introduce unnecessary complexity should be deferred until the core platform is stable.

## 8. Future Expansion

Potential post-release development areas include:

- Additional city support.
- Advanced geographic features.
- Offline map capabilities.
- Improved route intelligence.
- Expanded MERIDIAN activities.
- Infrastructure optimisation.
- Additional privacy-preserving communication mechanisms.

These are possibilities rather than release commitments.

## 9. Roadmap Maintenance

This document should be updated when:

- A phase is completed.
- A major feature is added or removed.
- Technical decisions change development dependencies.
- A security or privacy requirement changes.
- Team capacity affects the planned scope.

Actual progress must be distinguished from proposed work.

---

**TRAFFIX Development Team**  
*Development roadmap - Draft v0.1*