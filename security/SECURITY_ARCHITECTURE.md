# Security Architecture

**Project:** TRAFFIX  
**Architecture:** AEGIS  
**Document Version:** 0.1  
**Status:** Draft  
**Owner:** TRAFFIX Development Team

---

## 1. Purpose

This document defines the proposed security architecture of TRAFFIX.

AEGIS is the cross-cutting privacy and security architecture responsible for defining and enforcing security requirements across TRAFFIX components, including the Android application, social systems, location-sharing services, MERIDIAN, and communication infrastructure.

Its purpose is to ensure that security and privacy are architectural requirements rather than optional features.

This document describes the intended design. It does not claim that every control has already been implemented.

## 2. Security Objectives

AEGIS is designed around the following objectives:

- Protect user identity and account credentials.
- Prevent unauthorised access to location information.
- Enforce explicit and revocable user consent.
- Protect communication against interception and tampering.
- Minimise sensitive information stored or transmitted.
- Restrict access according to user permissions and component responsibilities.
- Limit the information available to relay infrastructure.
- Maintain security across ordinary friend-to-friend sharing and MERIDIAN sessions.

## 3. Architectural Principles

### 3.1 Privacy by Design

Privacy requirements must be considered during architecture, development, testing, and deployment.

### 3.2 Least Privilege

Every component and user receives only the permissions required for its intended function.

### 3.3 Default Denial

Access is denied unless a valid authorisation explicitly permits it.

### 3.4 Explicit Consent

Location sharing and participation in location-based activities require clear user authorisation.

### 3.5 Data Minimisation

Only information necessary for a documented purpose should be collected, processed, or retained.

### 3.6 Separation of Responsibilities

Identity, permissions, location processing, party coordination, and communication infrastructure must have clearly defined responsibilities.

## 4. Security Components

### 4.1 AEGIS Policy Layer

AEGIS defines the security requirements and authorisation rules used throughout TRAFFIX.

Responsibilities:

- Define access-control requirements.
- Validate permission requests.
- Enforce location-sharing restrictions.
- Define data-handling requirements.
- Establish security requirements for MERIDIAN.
- Define revocation and session-expiry behaviour.

AEGIS is a cross-cutting architecture, not a separate user-facing social feature.

### 4.2 Identity and Authentication

TRAFFIX is intended to support pseudonymous public-facing usernames.

The architecture must distinguish between:

- Display username.
- Internal account identifier.
- Authentication credentials.
- Authorisation permissions.

A display username must not be treated as proof of identity.

Authentication must establish that a user controls the relevant account before protected operations are permitted.

Credentials and authentication secrets must not be exposed through logs, public APIs, or ordinary application data.

### 4.3 Authorisation and Access Control

Authentication alone does not grant access to another user's information.

Every protected operation must be checked against the relevant permissions.

Location access should validate:

1. The requesting account.
2. The location owner.
3. The intended recipient.
4. The permission scope.
5. The permission's validity period.
6. Whether the permission has been revoked.
7. Whether any session-specific restrictions apply.

Invalid, expired, or revoked permissions must result in denial.

### 4.4 Location Security

Location information is classified as sensitive data.

The architecture must enforce:

- Location sharing disabled by default.
- Independent send and receive permissions.
- Explicit recipient selection.
- Time-limited sharing.
- Immediate revocation.
- No public location exposure by default.
- No permanent central location history by default.

Location updates must only be processed for authorised purposes.

### 4.5 Cryptographic Protection

TRAFFIX intends to use established cryptographic protocols and libraries rather than custom cryptographic algorithms.

The design should provide:

- Encryption in transit.
- Authenticated communication.
- Integrity protection.
- Secure key generation and storage.
- Appropriate key rotation and revocation procedures.
- End-to-end encryption for sensitive peer communication where implemented.

Cryptographic keys must not be hardcoded into public source code or committed to the repository.

The final protocol and key-management design must be reviewed before implementation.

### 4.6 Local Data Protection

Sensitive information stored on a device must be protected against unauthorised access.

The application should:

- Minimise locally retained sensitive information.
- Use platform-supported secure storage for secrets.
- Protect sensitive local databases where appropriate.
- Remove temporary data when its purpose expires.
- Avoid exposing sensitive information in diagnostic logs.
- Handle logout, account deletion, and permission revocation consistently.

Device compromise may still expose information available to the application. Local encryption does not eliminate this risk.

## 5. Communication Architecture

TRAFFIX is intended to support direct communication where technically feasible, with authorised relay infrastructure as a fallback.

### 5.1 Direct Communication

Where supported, devices may communicate directly.

Direct communication must still use authenticated and protected channels.

A direct connection must not bypass AEGIS permission checks.

### 5.2 Relay Infrastructure

Relay infrastructure may forward encrypted communication when direct connectivity is unavailable or impractical.

The relay should:

- Forward protected payloads.
- Avoid requiring plaintext location information.
- Avoid unnecessary storage of message contents.
- Retain only necessary operational metadata.
- Apply authentication and abuse-prevention controls.
- Avoid independently granting location permissions.

The relay may still observe technical metadata, including connection information, IP addresses, timing, and traffic volume. This limitation must be documented.

### 5.3 Communication Restrictions

Neither direct communication nor relay infrastructure may override user consent.

A successful network connection does not establish permission to access location information.

## 6. MERIDIAN Security Integration

MERIDIAN manages social coordination and Party Mode.

It must operate within AEGIS security requirements.

### 6.1 Party Creation

- Only authenticated users may create or join protected sessions.
- Invitations must be scoped to the intended session.
- Joining a party must require an explicit user action.
- Party membership must not automatically enable location sharing.

### 6.2 Host Permissions

A party host may manage permitted session functions, such as invitations and destination selection.

A host must not:

- Override participant location permissions.
- Force a participant to share location.
- Access information outside the session's authorised scope.
- Prevent a participant from revoking consent.

### 6.3 Session Lifecycle

Party sessions should have defined creation, active, and termination states.

When a session expires or ends:

- Session permissions must become invalid.
- Temporary session data should be removed according to retention rules.
- Participants must no longer receive session-based location updates.
- Rejoining must require valid authorisation.

## 7. Logging and Diagnostics

Security diagnostics should help identify operational failures and suspected abuse without unnecessarily collecting sensitive information.

Logs must not contain:

- Passwords or authentication secrets.
- Cryptographic private keys.
- Unnecessary precise location records.
- Plaintext sensitive communication.
- Private credentials or tokens.

Access to diagnostic information must be restricted.

Logging and retention requirements must be defined before production deployment.

## 8. Secure Development Requirements

Development must follow secure engineering practices.

The team should:

- Validate untrusted input.
- Avoid hardcoded secrets.
- Review dependencies.
- Use maintained cryptographic libraries.
- Apply permission checks on protected operations.
- Avoid exposing internal identifiers unnecessarily.
- Review changes affecting identity, location, and communication.
- Test failure cases, including revoked permissions and expired sessions.
- Keep security-sensitive configuration outside public source code.

Security-sensitive changes should receive additional review before merging.

## 9. Security Testing

Security testing should cover the following areas:

| Area | Required verification |
|---|---|
| Authentication | Invalid credentials are rejected |
| Authorisation | Unauthorised requests are denied |
| Location sharing | Sharing requires explicit permission |
| Revocation | Revoked access stops working |
| Expiry | Expired permissions cannot be reused |
| MERIDIAN | Hosts cannot override participant consent |
| Communication | Protected data is not sent as plaintext |
| Relay | Relay does not require plaintext location |
| Storage | Sensitive information is appropriately protected |
| Logging | Secrets and unnecessary location data are excluded |

These are proposed testing requirements, not evidence of completed security testing.

## 10. Failure Handling

Security failures must fail closed wherever practical.

Examples include:

- Invalid authentication: deny the operation.
- Missing permission: deny the operation.
- Expired permission: deny the operation.
- Revoked permission: deny the operation.
- Unavailable authorisation service: do not assume access is permitted.
- Invalid session state: reject the session operation.

Temporary network failures must not silently grant additional access.

## 11. Related Documents

This architecture works alongside:

- `SECURITY.md` - Public vulnerability reporting.
- `security/THREAT_MODEL.md` - Threat identification and risk assessment.
- `security/DATA_HANDLING.md` - Data classification and handling.
- `security/INCIDENT_RESPONSE.md` - Incident response procedures.
- `security/INCIDENT_REPORT.md` - Incident report template.
- `policies/PRIVACY_POLICY.md` - Privacy commitments.
- `policies/LOCATION_SHARING_POLICY.md` - Location-sharing rules.
- `policies/ACCESS_CONTROL.md` - Access and permission rules.
- `policies/ACCEPTABLE_USE.md` - User conduct requirements.

## 12. Implementation Status

This document describes the proposed security architecture of TRAFFIX.

The existence of a documented requirement does not mean the corresponding control has been implemented, tested, or independently verified.

Implementation must be tracked through development tasks, architecture decisions, and security tests.

---

**TRAFFIX Development Team**  
**AEGIS - Privacy & Trust Architecture**