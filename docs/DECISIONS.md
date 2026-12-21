# TRAFFIX - Architecture Decision Records

**Project:** TRAFFIX  
**Document Version:** 0.1  
**Status:** Active  
**Maintained By:** TRAFFIX Development Team

---

## 1. Purpose

This document maintains a record of significant architectural and technical decisions made during the development of TRAFFIX.

It provides transparency into:

- What was decided.
- Why the decision was made.
- What alternatives were considered.
- What consequences the decision introduces.
- Whether the decision is final, proposed, or superseded.

Decisions should be documented so that future contributors can understand the reasoning behind the system's design.

## 2. Decision Status

Each decision must have one of the following statuses:

| Status | Meaning |
|---|---|
| Proposed | Under discussion |
| Accepted | Approved for implementation |
| Implemented | Implemented and verified |
| Rejected | Considered but not selected |
| Superseded | Replaced by a newer decision |

A decision must not be marked as implemented merely because it has been accepted.

## 3. Decision Format

Each significant decision should follow this structure:

- **ID:** Unique decision identifier.
- **Title:** Short description.
- **Status:** Current decision status.
- **Date:** Date of the decision.
- **Context:** Problem or requirement.
- **Decision:** Selected approach.
- **Alternatives:** Other approaches considered.
- **Consequences:** Benefits, limitations, and trade-offs.

## 4. Recorded Decisions

### ADR-001 - Preserve the Original Java Implementation

**Status:** Accepted

**Context:**

TRAFFIX originated as a Class XI Java-based traffic management expert system.

The expanded platform introduces a different application architecture and must not erase the educational project's development history.

**Decision:**

Preserve the original Java implementation and its repository history while developing the expanded Android platform.

**Consequences:**

- The original educational implementation remains available.
- The expanded platform can evolve independently.
- Documentation must distinguish the original implementation from the expanded vision.
- Existing school-project requirements remain relevant.

### ADR-002 - Android as the Expanded Application Platform

**Status:** Proposed

**Context:**

The expanded TRAFFIX vision requires a mobile application capable of interacting with geographic information, device location services, and social functionality.

**Decision:**

Use native Android development as the initial application platform.

**Alternatives:**

- Cross-platform mobile development.
- Web-based application.
- Desktop-first development.

**Consequences:**

- Android-specific APIs can be used directly.
- Device location and permission handling can follow Android platform conventions.
- Development initially focuses on Android compatibility.
- Cross-platform support remains a possible future direction.

### ADR-003 - Pseudonymous Usernames

**Status:** Accepted

**Context:**

TRAFFIX should support social connectivity without requiring users to expose their real names publicly.

**Decision:**

Allow users to select display usernames while keeping internal account identifiers and authentication credentials separate.

**Consequences:**

- Public-facing identities do not need to expose real names.
- Usernames must not be treated as authentication credentials.
- Internal account identification remains separate from presentation.

### ADR-004 - Independent Location-Sharing Permissions

**Status:** Accepted

**Context:**

Friendship should not automatically grant access to another user's location.

**Decision:**

Location sharing will use independent sending and receiving permissions.

Users must be able to select recipients, limit sharing duration, and revoke permission.

**Consequences:**

- Friend connections and location permissions remain separate.
- Consent must be validated before protected location operations.
- Permission revocation must be enforced across communication paths.

### ADR-005 - AEGIS as a Cross-Cutting Security Architecture

**Status:** Accepted

**Context:**

Security and privacy requirements affect every major TRAFFIX component.

Implementing them independently in each feature could produce inconsistent permission handling.

**Decision:**

Establish AEGIS as the cross-cutting privacy and security architecture.

**Consequences:**

- Components must follow common security requirements.
- Access control and consent validation must remain consistent.
- Security responsibilities extend beyond a single development module.

### ADR-006 - MERIDIAN as the Party Mode Subsystem

**Status:** Accepted

**Context:**

TRAFFIX requires temporary group coordination functionality without mixing party-management logic into the entire application.

**Decision:**

Establish MERIDIAN as the dedicated Social Coordination and Party Mode subsystem.

**Consequences:**

- Party creation and session management remain modular.
- Host and participant permissions are clearly defined.
- Party membership does not automatically enable location sharing.
- MERIDIAN remains subject to AEGIS requirements.

### ADR-007 - Direct-First Communication with Relay Fallback

**Status:** Proposed

**Context:**

TRAFFIX requires communication between devices while attempting to minimise unnecessary dependence on central infrastructure.

Direct device communication may not always be possible because of network restrictions and connectivity limitations.

**Decision:**

Investigate a direct-first communication architecture with authorised relay fallback.

**Alternatives:**

- Centralised communication server.
- Direct-only communication.
- Relay-only communication.
- Hybrid direct and relay communication.

**Consequences:**

- Direct communication may reduce relay dependence.
- Relay fallback can improve connectivity.
- Additional signalling and connection-establishment infrastructure may be necessary.
- Relay metadata must be minimised and documented.
- The final communication protocol remains undecided.

### ADR-008 - Local-First Data Handling

**Status:** Accepted

**Context:**

Sensitive user information, especially location data, should not be unnecessarily centralised.

**Decision:**

Prioritise local-first data handling and minimise central retention of sensitive information.

**Consequences:**

- Device-side storage becomes important.
- Sensitive local information requires protection.
- Synchronisation and multi-device behaviour require careful design.
- Permanent centralised location history is not the default design.

### ADR-009 - Privacy by Default

**Status:** Accepted

**Context:**

Users should not have to navigate complex settings to prevent unwanted exposure of sensitive information.

**Decision:**

Sensitive sharing features should be disabled until explicitly authorised.

**Consequences:**

- Location sharing begins disabled.
- Permission grants must be explicit.
- Expired or revoked permissions must not remain active.
- User control takes priority over convenience.

## 5. Pending Architectural Decisions

The following decisions require further investigation and approval.

| ID | Topic | Current Status |
|---|---|---|
| ADR-010 | Map provider and geographic data source | Proposed |
| ADR-011 | Authentication implementation | Proposed |
| ADR-012 | Direct communication protocol | Proposed |
| ADR-013 | Relay infrastructure design | Proposed |
| ADR-014 | Cryptographic protocol and key management | Proposed |
| ADR-015 | Local database technology | Proposed |
| ADR-016 | Backend and signalling requirements | Proposed |
| ADR-017 | Android minimum supported version | Proposed |
| ADR-018 | Location update frequency and accuracy policy | Proposed |
| ADR-019 | Data retention and deletion implementation | Proposed |
| ADR-020 | Relay infrastructure service name | Proposed |

## 6. Decision Review

Decisions should be reviewed when:

- New technical constraints are discovered.
- A selected technology becomes unsuitable.
- Security or privacy implications change.
- A dependency becomes unavailable.
- Implementation reveals significant limitations.
- The project's scope changes.

A new decision should supersede an earlier decision rather than silently rewriting the project's history.

## 7. Contribution Guidelines

Team members may propose new decisions.

Proposals should include:

1. The problem being addressed.
2. The proposed solution.
3. Alternatives considered.
4. Technical implications.
5. Security and privacy implications.
6. Required changes to existing components.

Significant architectural decisions should be discussed before implementation.

## 8. Maintenance

This document is maintained by the TRAFFIX Development Team.

All accepted architectural decisions should be recorded here or in individual Architecture Decision Record files as the project grows.

---

**TRAFFIX Development Team**  
*Architecture Decision Records - Draft v0.1*