# TRAFFIX Data Handling Policy

**Version:** 0.1  
**Status:** Draft  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Project:** TRAFFIX Development

---

## 1. Purpose

This document establishes the requirements for collecting, processing, storing, transmitting, and deleting information within TRAFFIX.

Its purpose is to minimise unnecessary data exposure and ensure that every component handles information according to its intended function.

All TRAFFIX components must follow this policy.

## 2. Data Handling Principles

TRAFFIX follows these requirements:

- Collect only information necessary for a documented purpose.
- Prefer local device storage over centralised storage where feasible.
- Obtain appropriate permission before processing sensitive information.
- Restrict access according to defined roles and permissions.
- Encrypt sensitive information during storage and transmission.
- Establish retention periods for temporary information.
- Delete information when its purpose has ended, subject to applicable requirements.
- Avoid unnecessary duplication of personal information.
- Document all significant data flows.

## 3. Data Classification

TRAFFIX classifies information into four categories.

| Classification | Examples | Handling |
|---|---|---|
| Public | Public project information, chosen public usernames | May be publicly displayed |
| Internal | Application configuration, non-sensitive operational information | Restricted to authorised components |
| Confidential | Friend connections, private profile details, party membership | Access-controlled storage |
| Sensitive | Location coordinates, private credentials, cryptographic keys | Strict access controls and appropriate encryption |

Cryptographic keys and authentication secrets require additional protection regardless of their storage location.

## 4. Types of Information

### 4.1 Identity Information

May include:
- User-selected display names.
- Internal user identifiers.
- Authentication information.
- Public profile details.

Requirements:
- Real names must not be mandatory for public-facing identities.
- Internal identifiers must be distinct from display names.
- Authentication secrets must never be stored in plaintext.
- Private credentials must not be exposed to other users.

### 4.2 Location Information

May include:
- Current geographic coordinates.
- Location update timestamps.
- Location-sharing permissions.
- Intended recipients.

Requirements:
- Location must only be processed for authorised purposes.
- Location sharing must be opt-in.
- Updates must only reach authorised recipients.
- Location information must not be publicly exposed.
- Location history must not be retained by default.
- Temporary location information must have defined expiry rules.

### 4.3 Social Information

May include:
- Friend connections.
- Friend requests.
- Connection status.
- User-selected profile information.

Requirements:
- Users must control their connections.
- Friend relationships must not automatically grant location access.
- Private social information must not be exposed publicly without authorisation.

### 4.4 Party Information

May include:
- Party identifiers.
- Host and participant identifiers.
- Invitations.
- Session permissions.
- Shared destinations.
- Temporary coordination information.

Requirements:
- Party information must only be accessible to authorised participants and components.
- Host privileges must not override individual location-sharing permissions.
- Session information must have defined retention periods.
- Expired or terminated sessions must reject further access.

### 4.5 Technical Metadata

May include:
- IP addresses.
- Connection timestamps.
- Network status.
- Application diagnostic information.
- Relay delivery status.

Requirements:
- Collect only metadata necessary for operation, security, or troubleshooting.
- Avoid collecting unnecessary device identifiers.
- Restrict access to operational metadata.
- Define retention periods.
- Do not use diagnostic information for unrelated profiling.

## 5. Data Storage

TRAFFIX adopts a local-first storage model.

### Local Device Storage

The user's device should be the primary location for personal information wherever feasible.

Examples:
- Application preferences.
- Private settings.
- Local friend information.
- Local map cache.
- Private cryptographic credentials.

Sensitive credentials and cryptographic keys must use appropriate secure device facilities, such as Android Keystore.

### Temporary Infrastructure Storage

Infrastructure may temporarily process:
- Party session state.
- Relay delivery information.
- Temporary participant information.
- Connection coordination data.

Such information must have documented purposes, access restrictions, and expiry requirements.

TRAFFIX must not maintain a permanent central database of users' location histories as part of its default architecture.

## 6. Data Transmission

Information exchanged between TRAFFIX devices and infrastructure must use authenticated and appropriately encrypted communication.

Where end-to-end encryption is implemented:

1. The sending device encrypts the protected payload.
2. The encrypted payload is transmitted through an authorised communication path.
3. Relay infrastructure forwards the payload without needing to decrypt it.
4. The authorised receiving device verifies and decrypts the payload.

Sensitive information must not be transmitted through unprotected communication channels.

## 7. Access and Permissions

Access to information must follow the principle of least privilege.

- Users access their own private information.
- Friends receive only information explicitly shared with them.
- Party participants access only authorised party information.
- Hosts receive only the permissions granted by the party design.
- Infrastructure components process only information required for their responsibilities.
- Developers must not have unrestricted access to real user information during development or testing.

All access-control decisions must be enforced by the application or service, not merely by hiding information in the user interface.

## 8. Data Retention and Deletion

Every category of stored information must have a defined retention purpose and period.

Requirements:

- Temporary location updates must expire.
- Expired party sessions must be cleaned up.
- Unnecessary relay data must be discarded.
- Credentials must be invalidated when appropriate.
- User deletion requests must be handled according to documented procedures and applicable requirements.
- Backups must follow their own retention and deletion schedules.

Revoking sharing permissions stops future authorised delivery. It cannot guarantee removal of information already received or independently saved by another user.

## 9. Logging and Diagnostics

TRAFFIX must minimise sensitive information in application and infrastructure logs.

Logs must not contain:
- Plaintext cryptographic keys.
- Authentication secrets.
- Unnecessary precise location coordinates.
- Private message contents.
- Unnecessary personal profile information.

Security events should be recorded using minimal information sufficient for investigation.

Access to operational logs must be restricted and their retention documented.

## 10. Third-Party Processing

Any third-party service introduced into TRAFFIX must undergo an assessment covering:

- Information collected.
- Purpose of processing.
- Storage location.
- Retention practices.
- Access permissions.
- Security controls.
- Applicable privacy obligations.

Third-party integrations must not silently expand the information TRAFFIX collects.

## 11. Component Responsibilities

| Component | Data responsibility |
|---|---|
| TRAFFIX Application | Local information and user interactions |
| AEGIS | Identity, permissions, privacy enforcement and security requirements |
| MERIDIAN | Temporary party and participant coordination |
| Relay Infrastructure | Encrypted message delivery and necessary connection metadata |
| Local Database | Protected local application information |

No component should receive unrestricted access to all TRAFFIX information.

## 12. Development and Testing

Development environments must use synthetic or anonymised test information wherever possible.

Developers must:
- Never commit credentials or private keys.
- Avoid using real users' location information in test datasets.
- Keep development and production environments separate.
- Review dependencies and external services.
- Document new data collection before introducing it.
- Test permission revocation and data expiry.

## 13. Policy Enforcement

AEGIS is responsible for defining and enforcing TRAFFIX's privacy and data-handling requirements.

Every new feature must be evaluated before implementation to determine:

1. What information it requires.
2. Why that information is necessary.
3. Where the information is processed.
4. Which components can access it.
5. How it is protected.
6. How long it is retained.
7. How it is deleted.

Features that cannot satisfy the applicable privacy requirements must not be approved for release until the issues are addressed.

## 14. Related Documentation

- `policies/PRIVACY_POLICY.md`
- `policies/LOCATION_SHARING_POLICY.md`
- `policies/ACCESS_CONTROL.md`
- `security/SECURITY.md`
- `security/THREAT_MODEL.md`
- `security/INCIDENT_RESPONSE.md`
- `docs/ARCHITECTURE.md`

---

**Maintained by:** TRAFFIX Development Team  
**Policy Architecture:** AEGIS – Privacy & Trust Architecture  
**Related Subsystem:** MERIDIAN – Social Coordination & Party Systems  
**Implementation Status:** Proposed; technical enforcement is under development.