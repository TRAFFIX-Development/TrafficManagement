# TRAFFIX Privacy Policy

**Version:** 0.1  
**Status:** Draft  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Project:** TRAFFIX Development

---

## 1. Purpose

TRAFFIX is a privacy-focused urban mobility and social coordination platform.

This policy establishes how TRAFFIX handles personal information, user identities, location data, and communication between users.

The objective is to ensure that users retain meaningful control over their information while minimising unnecessary data collection, storage, and disclosure.

Privacy is a fundamental design requirement of TRAFFIX.

## 2. Core Privacy Principles

TRAFFIX follows these principles:

- **Privacy by Design:** Privacy must be considered throughout development.
- **User Autonomy:** Users control their personal information and sharing permissions.
- **Data Minimisation:** Only necessary information should be collected.
- **Pseudonymity:** Users may operate using self-selected usernames.
- **Explicit Consent:** Sensitive information must not be shared without authorisation.
- **Transparency:** Data processing practices must be documented.
- **Limited Retention:** Information should not be retained longer than necessary.
- **Security:** Information must be protected against unauthorised access.

## 3. User Identity

TRAFFIX supports pseudonymous identities.

1. Users may choose their own display names.
2. Real names are not required for public-facing profiles.
3. Internal identifiers must distinguish users independently of display names.
4. Authentication must prevent straightforward identity impersonation.
5. Private credentials and cryptographic keys must be securely managed.
6. Private profile information must not be publicly exposed by default.

Pseudonymity does not guarantee complete anonymity. Technical metadata may still reveal information about users.

## 4. Location Privacy

Location information is considered sensitive personal information.

TRAFFIX follows these requirements:

- Location sharing must be disabled by default.
- Sending and receiving permissions must be independent.
- Accepting a friend request must not automatically grant location access.
- Users must choose who can receive their location.
- Sharing permissions may be temporary.
- Users must be able to revoke permissions.
- Permanent location history must not be enabled by default.
- Location information must not be publicly accessible without explicit authorisation.

Revoking permission prevents future authorised updates but cannot guarantee deletion of information already received by another device.

## 5. Data Collection

TRAFFIX aims to minimise personal information collection.

Depending on implemented functionality, information may include:

- Pseudonymous user identifiers.
- User-selected profile information.
- Friend connection information.
- Location updates during authorised sharing.
- Party membership and session information.
- Technical metadata required for communication and security.

Information must only be processed for documented purposes.

TRAFFIX must not collect unrelated personal information for advertising or behavioural profiling.

## 6. Data Storage and Retention

TRAFFIX follows a local-first storage approach wherever technically feasible.

- Personal settings should remain on the user's device.
- Private cryptographic keys should use secure device storage.
- Location updates should be treated as temporary information.
- Party session information should have defined expiry periods.
- Unnecessary location history should not be maintained.
- Server-side information must have documented retention and deletion requirements.

Local storage must also be protected against unauthorised access.

## 7. Communication and Encryption

TRAFFIX intends to use authenticated and encrypted communication.

Where end-to-end encryption is implemented:

- Information should be encrypted on the sending device.
- Only authorised recipient devices should be able to decrypt protected payloads.
- Relay infrastructure should forward encrypted information without requiring access to its contents.
- Cryptographic keys must be managed securely.
- Established cryptographic protocols and libraries must be used.

Network metadata, including connection information and IP addresses, may remain visible to infrastructure providers. Such exposure must be minimised where feasible.

## 8. Third-Party Services

TRAFFIX aims to minimise dependence on unnecessary third-party services.

Any external service used by TRAFFIX must undergo a privacy assessment.

Access to personal information must be restricted to what is necessary for the service's documented purpose.

Third-party services must not receive unrestricted access to users' location information.

## 9. MERIDIAN – Party Mode Privacy

MERIDIAN operates under the privacy requirements established by AEGIS.

- Joining a party does not automatically enable location sharing.
- Participants independently control location permissions.
- Party hosts cannot override individual privacy decisions.
- Party sessions must have defined lifecycles.
- Expired sessions must reject further access.
- Temporary session information must follow documented retention rules.

## 10. User Controls

TRAFFIX intends to provide users with the ability to:

- Change their display names.
- Manage friend connections.
- Review active location-sharing permissions.
- Stop sharing their location.
- Leave parties.
- Manage locally stored information.
- Request deletion of account-associated information where applicable.

## 11. Security Incidents

Suspected unauthorised access, information disclosure, or compromise must be handled according to:

`security/INCIDENT_RESPONSE.md`

Relevant incidents must be investigated and documented. Affected users must be notified where required by applicable law.

## 12. Policy Updates

This policy may evolve as TRAFFIX develops.

Changes affecting user privacy must be reviewed and documented before implementation.

Significant changes should be communicated clearly to users.

## 13. Privacy Commitment

TRAFFIX is built around one fundamental principle:

**Users should remain in control of their identity, information, and location.**

The platform aims to collect less, expose less, retain less, and protect what users choose to share.

---

**Maintained by:** TRAFFIX Development Team  
**Policy Architecture:** AEGIS  
**Related Subsystem:** MERIDIAN  
**Implementation Status:** Proposed; technical enforcement is under development.