# TRAFFIX Acceptable Use Policy

**Document:** `policies/ACCEPTABLE_USE.md`  
**Version:** 0.1  
**Status:** Proposed  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Applies To:** All TRAFFIX users, services, and components

---

## 1. Purpose

This policy establishes acceptable and prohibited uses of TRAFFIX.

TRAFFIX is designed to support privacy-focused map exploration, consent-based location sharing, and social coordination.

Every user is expected to respect the privacy, permissions, and autonomy of other users.

## 2. Scope

This policy applies to:

- Registered and pseudonymous users.
- Friend connections and location-sharing relationships.
- MERIDIAN Party Mode sessions.
- Infrastructure and relay services.
- Developers, maintainers, and authorised administrators.
- Any future TRAFFIX component that processes user information.

## 3. Acceptable Use

Users may:

- Create and use a pseudonymous display username.
- Explore supported maps and geographic information.
- Send and receive friend requests.
- Share their location with explicitly authorised recipients.
- Independently enable or disable location sharing.
- Revoke location-sharing permissions at any time.
- Create, join, and leave MERIDIAN parties.
- Use party features for legitimate group coordination and activities.
- Report suspicious behaviour, privacy violations, or technical issues.
- Manage their own privacy and account settings.

All actions must respect the permissions and choices of other users.

## 4. Prohibited Use

The following activities are prohibited.

### 4.1 Location Misuse

Users must not:

- Attempt to obtain another user's location without permission.
- Use TRAFFIX to stalk, monitor, intimidate, or harass another person.
- Circumvent location-sharing restrictions.
- Redistribute another user's location without authorisation.
- Attempt to preserve location information beyond its permitted purpose.
- Misrepresent their location-sharing status.

### 4.2 Identity and Account Misuse

Users must not:

- Impersonate another person or organisation.
- Access another user's account without authorisation.
- Attempt to bypass authentication.
- Exploit pseudonymous usernames to deceive, threaten, or harass others.
- Manipulate identity or account information to gain unauthorised access.

A display username does not establish a user's real-world identity.

### 4.3 MERIDIAN Misuse

Users must not:

- Add people to parties without respecting the applicable invitation and joining controls.
- Use party membership to obtain unauthorised location access.
- Misuse host privileges to override individual privacy choices.
- Continue accessing party information after their authorisation expires or is revoked.
- Use party sessions to harass, deceive, or track participants.

Party participation does not automatically grant permission to receive someone's location.

### 4.4 Technical and Infrastructure Misuse

Users and developers must not:

- Attempt to bypass AEGIS permission checks.
- Exploit vulnerabilities to access protected information.
- Interfere with relay or communication services.
- Introduce malicious code or unauthorised data collection.
- Access, modify, or disclose data outside their authorised responsibilities.
- Deliberately disrupt TRAFFIX services or other users' access.

## 5. Consent and User Autonomy

Consent must be explicit, understandable, and revocable.

- Friendship does not imply location-sharing consent.
- Party membership does not imply location-sharing consent.
- A user may decline invitations or requests.
- Users may leave parties without being required to justify their decision.
- Revoking permission must prevent future access within the system's implemented capabilities.

No user should be pressured into sharing their location.

## 6. Developer and Maintainer Responsibilities

Developers and maintainers must:

- Follow the project's privacy and security documentation.
- Avoid collecting unnecessary personal information.
- Use test accounts and synthetic location data during development.
- Never use real user location data for testing without appropriate authorisation.
- Keep credentials and private keys out of source control.
- Report vulnerabilities through the project's designated security process.
- Avoid adding tracking or analytics functionality without documented review and approval.

Access to production data must be restricted and justified.

## 7. Reporting Misuse

Users should be able to report:

- Unauthorised location access.
- Harassment or impersonation.
- Suspicious friend requests or party invitations.
- Suspected security vulnerabilities.
- Unexpected access to private information.

Reports should contain only the information necessary to investigate the issue.

The project team should establish a reporting channel and response procedure before public deployment.

## 8. Enforcement

Depending on the severity and nature of a violation, the project team may:

- Review the reported activity.
- Revoke affected permissions or sessions.
- Restrict access to relevant features.
- Temporarily suspend or permanently disable accounts where supported.
- Apply technical safeguards to prevent repeated misuse.
- Document and investigate security incidents.

Enforcement actions should be proportionate, documented, and consistent with the project's privacy principles.

## 9. Relationship With Other Policies

This document should be read alongside:

- `policies/PRIVACY_POLICY.md`
- `policies/LOCATION_SHARING_POLICY.md`
- `policies/ACCESS_CONTROL.md`
- `security/DATA_HANDLING.md`
- `security/SECURITY.md`

AEGIS defines the privacy and trust requirements that apply across TRAFFIX.

MERIDIAN must follow these requirements whenever it handles party membership, invitations, sessions, or location-related coordination.

## 10. Policy Review

This policy should be reviewed whenever:

- New social or location-sharing features are introduced.
- MERIDIAN receives significant new functionality.
- AEGIS permission or identity architecture changes.
- A security or privacy incident reveals a policy gap.
- The project moves toward public deployment.

Changes should be documented and versioned.

---

**Implementation Note:** This document describes proposed project rules. It does not claim that all enforcement mechanisms, reporting systems, or account restrictions are currently implemented.