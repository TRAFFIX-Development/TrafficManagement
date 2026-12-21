# TRAFFIX Threat Model

**Document:** `security/THREAT_MODEL.md`  
**Version:** 0.1  
**Status:** Proposed  
**Owner:** AEGIS – Privacy & Trust Architecture  
**Applies To:** TRAFFIX application, MERIDIAN, and supporting infrastructure

---

## 1. Purpose

This document identifies potential security and privacy threats affecting TRAFFIX.

The threat model helps developers understand:

- What information and systems need protection.
- Which users, services, and components require access.
- What could go wrong.
- What safeguards should be implemented.
- Which risks require further assessment.

This document is intended to evolve alongside the project architecture.

## 2. System Overview

TRAFFIX is designed as a privacy-focused mapping and social coordination platform.

Its proposed components include:

| Component | Responsibility |
|---|---|
| TRAFFIX Android Application | User interface, maps, and account interactions |
| AEGIS | Identity, permissions, privacy, and security enforcement |
| MERIDIAN | Party creation, invitations, membership, and coordination |
| Communication Infrastructure | Message delivery, relay, and connection coordination |
| Local Storage | Device-side user data and application state |

The system supports pseudonymous identities and independently controlled location-sharing permissions.

## 3. Assets Requiring Protection

The following assets require security controls.

### 3.1 Identity Information

- Internal user identifiers.
- Authentication credentials.
- Session tokens.
- Public display usernames.
- Cryptographic keys.

### 3.2 Location Information

- Current location.
- Location updates.
- Location-sharing permissions.
- Recipient lists.
- Location-sharing duration and status.

### 3.3 Social Information

- Friend relationships.
- Friend requests.
- Invitations.
- Block and restriction settings.

### 3.4 MERIDIAN Information

- Party membership.
- Party invitations.
- Host and participant permissions.
- Party destinations.
- Session information.

### 3.5 Infrastructure Information

- Relay metadata.
- Service credentials.
- Communication endpoints.
- Configuration and operational logs.

## 4. Threat Actors

TRAFFIX considers the following potential threat sources.

| Threat Actor | Potential Objective |
|---|---|
| Malicious User | Abuse social or location-sharing features |
| Unauthorised User | Access protected accounts or information |
| Compromised Device | Expose locally stored information |
| Malicious Application | Collect information without authorisation |
| Infrastructure Attacker | Disrupt or compromise supporting services |
| Insider Threat | Misuse authorised development or administrative access |

These categories describe potential risks and do not imply that any particular person or group is attacking TRAFFIX.

## 5. Threat Categories

### 5.1 Identity and Authentication Threats

Potential risks:

- Account impersonation.
- Credential exposure.
- Unauthorised session access.
- Weak account recovery.
- Session misuse.

Proposed safeguards:

- Secure authentication.
- Protected credential storage.
- Session expiry and revocation.
- Separation of public usernames and internal identifiers.
- Validation of sensitive account operations.

### 5.2 Location Privacy Threats

Potential risks:

- Unauthorised location access.
- Accidental location exposure.
- Sharing beyond the intended recipient.
- Continued access after permission revocation.
- Excessive location retention.

Proposed safeguards:

- Location sharing disabled by default.
- Explicit sender consent.
- Independent recipient permissions.
- Time-limited sharing.
- Permission validation through AEGIS.
- Data minimisation and retention limits.

### 5.3 Social Engineering and Abuse

Potential risks:

- Impersonation.
- Deceptive friend requests.
- Harassment through location-sharing features.
- Pressure to join parties or share location.
- Misuse of pseudonymous identities.

Proposed safeguards:

- Clear permission indicators.
- User-controlled friend relationships.
- Blocking and reporting mechanisms.
- Explicit consent.
- Restricted access to sensitive features.

### 5.4 MERIDIAN Threats

Potential risks:

- Unauthorised party access.
- Invitation misuse.
- Excessive host privileges.
- Access after leaving or expiry.
- Location permissions being incorrectly inherited from party membership.

Proposed safeguards:

- Validated invitations.
- Defined host and participant roles.
- Independent location-sharing consent.
- Session expiry.
- AEGIS-enforced permission checks.

### 5.5 Communication and Relay Threats

Potential risks:

- Exposure of communication contents.
- Unauthorised access to transmitted information.
- Metadata exposure.
- Service disruption.
- Misconfigured relay permissions.

Proposed safeguards:

- Encrypted communication.
- Authenticated requests.
- Minimal metadata retention.
- Restricted infrastructure access.
- Defined fallback behaviour.
- No reliance on relay infrastructure to make privacy decisions.

### 5.6 Local Device Threats

Potential risks:

- Unauthorised device access.
- Exposure of locally stored data.
- Lost or compromised devices.
- Insecure application configuration.

Proposed safeguards:

- Appropriate platform storage protections.
- Minimal local retention.
- Secure session management.
- User-controlled logout and revocation.
- Avoidance of sensitive diagnostic logs.

## 6. Trust Boundaries

TRAFFIX must treat the following boundaries as security-sensitive:

1. User interface to application logic.
2. Application logic to AEGIS.
3. AEGIS to local storage.
4. One user's device to another user's device.
5. Application to communication infrastructure.
6. MERIDIAN to AEGIS permission enforcement.
7. Development and maintenance environments to deployed services.

Information crossing these boundaries must be validated and protected according to its sensitivity.

## 7. Core Security Principles

TRAFFIX follows these principles:

- **Least Privilege:** Components and users receive only the access they require.
- **Default Denial:** Access is denied unless explicitly authorised.
- **Privacy by Design:** Privacy requirements influence architecture from the beginning.
- **Data Minimisation:** Collect and retain only necessary information.
- **Explicit Consent:** Sensitive sharing requires clear user approval.
- **Revocability:** Permissions must be capable of being withdrawn.
- **Defence in Depth:** Multiple safeguards should protect sensitive operations.
- **Fail Securely:** Errors must not grant additional permissions.
- **Transparency:** Users should understand when and how their information is used.

## 8. Risk Assessment

Risks should be evaluated using likelihood and impact.

| Risk | Potential Impact | Priority |
|---|---|---|
| Unauthorised location access | High | Critical |
| Account compromise | High | High |
| Permission validation failure | High | Critical |
| Party membership abuse | Medium–High | High |
| Relay metadata exposure | Medium | Medium |
| Local data exposure | High | High |
| Service disruption | Medium | Medium |

These are preliminary qualitative assessments, not results of a completed security audit.

## 9. Security Assumptions and Limitations

The current design makes the following assumptions:

- Users have control over their own devices.
- Device operating systems provide basic application security facilities.
- Network connectivity may be unreliable.
- Direct device-to-device communication may not always be possible.
- Relay infrastructure may observe limited connection metadata.
- Encryption cannot prevent information from being exposed by a compromised endpoint or an authorised recipient.

TRAFFIX must not promise absolute anonymity, complete protection against compromised devices, or zero metadata exposure.

## 10. Risk Review and Updates

This threat model must be reviewed when:

- A new communication method is introduced.
- Location-sharing functionality changes.
- AEGIS permission architecture changes.
- MERIDIAN gains new capabilities.
- New infrastructure services are introduced.
- A security incident reveals an unconsidered threat.

New risks and mitigation decisions should be documented in `docs/DECISIONS.md`.

## 11. Related Documentation

- `SECURITY.md`
- `security/SECURITY_ARCHITECTURE.md`
- `security/DATA_HANDLING.md`
- `security/INCIDENT_RESPONSE.md`
- `policies/PRIVACY_POLICY.md`
- `policies/LOCATION_SHARING_POLICY.md`
- `policies/ACCESS_CONTROL.md`
- `policies/ACCEPTABLE_USE.md`

---

**Implementation Note:** This threat model describes proposed risks and safeguards. It is not a penetration-test report or security certification. All proposed safeguards require implementation and verification. 