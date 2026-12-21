# TRAFFIX Location Sharing Policy

**Version:** 0.1  
**Status:** Draft  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Related Subsystem:** MERIDIAN – Social Coordination & Party Systems

---

## 1. Purpose

This policy defines how location information is shared, received, processed, and revoked within TRAFFIX.

Its objective is to ensure that location sharing remains voluntary, transparent, permission-controlled, and limited to authorised recipients.

Users retain control over whether their location is shared, who receives it, and how long sharing remains active.

## 2. Core Principles

TRAFFIX location sharing follows these principles:

- **Opt-in:** Location sharing is disabled by default.
- **Explicit Consent:** Users must authorise location sharing.
- **Independent Permissions:** Sending and receiving location information are separate permissions.
- **Recipient Control:** Users select who can receive their location.
- **Limited Duration:** Sharing may be time-limited.
- **Revocability:** Permissions can be withdrawn at any time.
- **Data Minimisation:** Only necessary location information is transmitted.
- **No Public Tracking:** Personal locations are not publicly accessible by default.

## 3. Location Permissions

TRAFFIX distinguishes between two independent permissions.

### 3.1 Send Location

Allows an authorised recipient to receive the user's location updates.

Requirements:
- Must require explicit user consent.
- Must identify the intended recipient or authorised group.
- Must have a defined permission state.
- Must support revocation.
- Must not be enabled automatically through friendship or party membership.

### 3.2 Receive Location

Allows a user to receive location updates from another user.

Requirements:
- Must be independently configurable.
- Must only display information from authorised senders.
- Must respect the sender's sharing permissions.
- Must stop receiving future updates when the relevant permission expires or is revoked.

Granting one permission does not automatically grant the other.

## 4. Friend-to-Friend Sharing

Location sharing between friends must follow an explicit authorisation process.

1. Users establish an authenticated friend connection.
2. One user chooses to share their location.
3. The intended recipient is selected.
4. The sharing permission is established.
5. Location updates are transmitted through an authorised communication path.
6. The recipient receives updates while permission remains active.

A friend connection alone must never grant location access.

Users must be able to manage individual sharing permissions without removing the underlying friendship.

## 5. Permission Duration

TRAFFIX should support configurable sharing durations.

Examples include:
- Temporary sharing for a limited period.
- Sharing until manually revoked.
- Sharing for the duration of an authorised group session.

Requirements:
- Temporary permissions must expire automatically.
- Expired permissions must not be silently renewed.
- Users must be able to review active permissions.
- Renewal must require appropriate user authorisation.

## 6. Location Transmission

Location updates must be transmitted using authenticated and appropriately encrypted communication.

TRAFFIX supports the following intended communication approaches:

### Direct Communication

Devices attempt to communicate directly when technically feasible and appropriately secured.

### Relay Communication

When direct communication is unavailable, authorised relay infrastructure may forward encrypted location payloads.

Requirements:
- Location payloads must be protected before transmission.
- Relay infrastructure should not need access to plaintext coordinates.
- Only authorised recipients should be able to decrypt protected updates.
- Necessary connection metadata must be minimised.
- Unauthorised transmission paths must be rejected.

The selected communication method must not change the user's sharing permissions.

## 7. MERIDIAN Party Mode

MERIDIAN supports group activities and temporary location coordination.

Party participation does not automatically enable location sharing.

Requirements:

1. Participants must explicitly choose whether to share their location.
2. Location permissions must remain individually controlled.
3. Hosts must not override participant permissions.
4. Party membership must be authenticated.
5. Location updates must only reach authorised participants.
6. Leaving a party must stop future party-based location delivery.
7. Expired sessions must reject further access.
8. Temporary party location information must follow the applicable retention requirements.

A party host may manage the session but does not own the participants' location information.

## 8. Revocation and Termination

Users must be able to withdraw location-sharing permissions at any time.

Revocation must:
- Invalidate the relevant sharing permission.
- Stop future authorised location delivery.
- Prevent further access through the revoked permission.
- Update the relevant session or permission state.
- Remove temporary server-side information when no longer required.

Revocation must not depend on the recipient approving the decision.

Information already received, independently stored, or captured by another device cannot necessarily be retrieved or deleted remotely.

## 9. Location Storage and Retention

TRAFFIX follows a temporary-first location model.

- Location history must not be maintained by default.
- Location updates should remain temporary.
- Unnecessary historical coordinates must not be retained.
- Relay infrastructure must not create permanent location histories.
- Expired session data must be cleaned up.
- Any optional local history feature must be separately designed with explicit user controls and retention settings.

## 10. Location Accuracy and Transparency

TRAFFIX must communicate location-sharing status clearly.

Users should be able to identify:
- Whether location sharing is active.
- Which recipients have access.
- Whether sharing is temporary or ongoing.
- When a permission expires.
- Whether location updates are unavailable.

The application must not imply that a location is current when the available information is outdated.

## 11. Platform Permissions

TRAFFIX must respect the operating system's location permissions.

- Users must be informed why location access is needed.
- Location access must be requested when relevant to a feature.
- Background location access must not be assumed.
- Users must be able to revoke operating-system permissions.
- The application must handle denied or unavailable permissions safely.

## 12. Prohibited Practices

TRAFFIX must not:

- Enable location sharing without user authorisation.
- Automatically expose locations to all friends.
- Allow party hosts to bypass individual permissions.
- Publicly expose private location information.
- Maintain unnecessary permanent location histories.
- Continue authorised delivery after permission revocation.
- Use location information for unrelated profiling or advertising.
- Conceal active location-sharing status from users.

## 13. Enforcement

AEGIS is responsible for defining and enforcing the privacy requirements of this policy.

MERIDIAN must implement party-related location coordination in accordance with these requirements.

All location-sharing features must undergo permission, security, and privacy testing before release.

## 14. Related Documentation

- `policies/PRIVACY_POLICY.md`
- `policies/ACCESS_CONTROL.md`
- `security/DATA_HANDLING.md`
- `security/THREAT_MODEL.md`
- `docs/ARCHITECTURE.md`

---

**Maintained by:** TRAFFIX Development Team  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Related Subsystem:** MERIDIAN  
**Implementation Status:** Proposed; technical enforcement is under development.