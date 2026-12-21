# TRAFFIX Access Control Policy

**Version:** 0.1  
**Status:** Draft  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Related Subsystem:** MERIDIAN – Social Coordination & Party Systems

---

## 1. Purpose

This policy defines how access to TRAFFIX resources and information is granted, restricted, verified, and revoked.

Its objective is to prevent unauthorised access to user information, location updates, social connections, and party sessions.

All TRAFFIX components must follow the access-control requirements established in this document.

## 2. Core Principles

TRAFFIX adopts the following access-control principles:

- **Least Privilege:** Every user and component receives only the permissions necessary for its function.
- **Explicit Authorisation:** Access must be granted through a valid permission.
- **Default Denial:** Access is denied unless explicitly authorised.
- **Separation of Permissions:** Different permissions must be independently managed.
- **Revocability:** Access permissions must be withdrawable.
- **Authentication:** Users and services must establish their identity before accessing protected resources.
- **Continuous Validation:** Permissions must be checked when protected operations are performed.

## 3. Identity and Authentication

Every TRAFFIX user must have a unique internal identifier independent of their display name.

Requirements:

1. Usernames must not be treated as authentication credentials.
2. Protected operations must require authenticated identities.
3. Internal identities must be verified before access is granted.
4. Authentication credentials must be securely managed.
5. Invalid or expired authentication sessions must be rejected.
6. Identity changes must not automatically transfer permissions to another user.

## 4. Access Categories

TRAFFIX distinguishes between the following access categories:

| Category | Description |
|---|---|
| User | An individual using TRAFFIX |
| Friend | An authenticated user with an established connection |
| Location Recipient | A user authorised to receive another user's location |
| Party Host | A user responsible for managing a MERIDIAN session |
| Party Participant | An authenticated member of a MERIDIAN session |
| Infrastructure Service | A service authorised to perform specific system operations |
| Developer | A project contributor working within development environments |

These categories do not automatically grant access to private information.

## 5. User Permissions

Users retain control over their own private information.

They must be able to:

- Manage their display names.
- Manage friend connections.
- Grant or revoke location-sharing permissions.
- Control location reception independently.
- Review active permissions.
- Leave party sessions.
- Manage available privacy settings.

A user's permissions must not be changed silently by another user.

## 6. Friend Access

Friendship establishes a social connection, not unrestricted information access.

Requirements:

- Friends cannot automatically access each other's location.
- Private profile information remains restricted.
- Location access requires separate authorisation.
- Users may remove connections.
- Removing a friend must invalidate permissions dependent on that friendship, according to the documented rules.

## 7. Location Access Control

Location information requires strict access control.

A location request must be authorised against:

1. The sender's identity.
2. The intended recipient's identity.
3. The sender's active sharing permission.
4. The permission's scope.
5. Its expiry or revocation status.
6. Any applicable session restrictions.

If any required condition fails, access must be denied.

Receiving permission does not grant the recipient permission to share another user's location with additional people.

## 8. MERIDIAN Party Access

MERIDIAN uses session-based access control.

### Party Host

The host may:
- Create and manage a party.
- Issue invitations.
- Manage participant membership.
- Configure permitted party activities.
- End the session.

The host may not:
- Override individual location-sharing permissions.
- Access private information outside the party's authorised scope.
- Extend another participant's permissions without authorisation.

### Party Participant

A participant may:
- View authorised party information.
- Participate in group activities.
- Share location voluntarily.
- Leave the party.
- Manage their own applicable permissions.

Participants must not gain administrative privileges merely by joining a party.

## 9. Infrastructure Access

Infrastructure services must operate with limited privileges.

Requirements:

- Services must authenticate before performing protected operations.
- Each service must have a documented purpose.
- Relay services must not require unrestricted access to plaintext location data.
- Session-management services must only access information necessary for coordination.
- Administrative access must be restricted.
- Development credentials must not be reused in production.

Infrastructure access must not bypass user-level permissions.

## 10. Permission Lifecycle

Every permission must have a defined lifecycle.

**Grant → Validate → Use → Expire or Revoke**

Requirements:

- Permissions must have an identifiable owner.
- Permissions must specify their intended scope.
- Temporary permissions must have expiry conditions.
- Revoked permissions must no longer authorise new operations.
- Expired permissions must be rejected.
- Permission changes must take effect across relevant services.

## 11. Access Denial

Access must be denied when:

- Authentication fails.
- The requested permission does not exist.
- A permission has expired.
- A permission has been revoked.
- The requester is outside the authorised scope.
- Party membership is invalid.
- The requested operation exceeds the requester's privileges.

The application must not reveal unnecessary private information when rejecting a request.

## 12. Administrative and Developer Access

Developer and administrative access must be limited to legitimate operational requirements.

- Developers should use synthetic test data.
- Production user information must not be accessed unnecessarily.
- Secrets must not be committed to the repository.
- Privileged operations must be restricted and documented.
- Administrative credentials must be protected.
- Debugging tools must not expose sensitive user information by default.

## 13. Enforcement and Auditing

AEGIS is responsible for defining and enforcing access-control requirements.

All application and infrastructure components must validate permissions before executing protected operations.

Security-relevant events should be recorded using minimal metadata.

Testing must cover:
- Unauthorised location requests.
- Expired permissions.
- Revoked permissions.
- Invalid party membership.
- Host privilege restrictions.
- Unauthorised infrastructure operations.
- Attempts to access information outside an authorised scope.

## 14. Related Documentation

- `policies/PRIVACY_POLICY.md`
- `policies/LOCATION_SHARING_POLICY.md`
- `security/SECURITY.md`
- `security/DATA_HANDLING.md`
- `security/THREAT_MODEL.md`
- `docs/ARCHITECTURE.md`

---

**Maintained by:** TRAFFIX Development Team  
**Policy Owner:** AEGIS – Privacy & Trust Architecture  
**Related Subsystem:** MERIDIAN  
**Implementation Status:** Proposed; technical enforcement is under development.