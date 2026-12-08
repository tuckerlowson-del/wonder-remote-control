# Phase 2 — trusted pairing and consent-based sessions

## Goal
Make reconnecting to a previously paired device fast without turning the Companion into a hidden, permanently privileged agent.

## Connection modes
- **Tailscale mode:** connect over the user's own Tailscale network using the peer's Tailscale address. The app must not attempt to install, configure, or bypass Tailscale controls. Both devices must already be authorized in the same tailnet. Show the selected peer and connection state.
- **Standard internet mode:** use an authenticated signalling service and WebRTC. Use short-lived pairing challenges, device-bound keys, TLS, replay protection, rate limits, and TURN where direct peer connectivity fails.
- Never silently fall back between modes. Show which route is active and let the user choose.

## Pairing and remembered devices
1. Companion displays a short-lived one-time pairing code and QR.
2. Controller redeems it; both devices display matching identity fingerprints.
3. Companion owner confirms the Controller identity.
4. Store a revocable device key, not a permanent grant to every device capability.
5. On later connections, an already trusted Controller can request a session without repeating setup. Companion shows a persistent, unmistakable active-session indicator and a local stop/revoke control.

## Session permissions
- Screen: Android MediaProjection system consent is required for each new capture session; do not cache or reuse its result.
- Contacts: request Android runtime permission when needed, explain the exact fields and purpose, and require a clear, per-session share action. Do not upload the address book in the background.
- Location: request runtime permission and share only while a session is active; indicate when location is being shared.
- Camera and microphone: require Android permission plus a visible in-app start action; show active indicators and stop controls.
- Files/photos: use Android's system Photo Picker or Storage Access Framework so the owner selects the specific items.
- Remote input: separate capability, explicitly enabled by the device owner for the active session, with a visible indicator and immediate stop.
- No "allow everything forever" switch. Android grants, app-level consent, and session authorization are separate controls.

## Companion experience
Keep the home screen simple: pairing code/QR, trusted Controller identity, current connection mode, and a clear session status. During an active session show the shared capabilities and a prominent Stop session action. Do not hide the Companion UI or notification.

## Security and reliability requirements
- Mutual authentication; device-bound private keys stored with Android Keystore.
- Short-lived one-time pairing challenges; server-side expiry and single-use enforcement.
- Encrypt signalling and media; never log pairing secrets or personal data.
- Revoke a Controller locally and remotely; rotate credentials after revocation.
- Explicit session expiry and disconnect on authentication failure.
- Audit events record capability name and timestamps, not contact contents, photos, audio, or screen contents.
- Test Android 14+ permission flows, process death, network changes, revoked permissions, and Tailscale unavailable state.

## Phase 2 implementation order
1. Build the pairing state machine and trusted-device registry.
2. Add explicit Tailscale and standard-internet connection selection.
3. Add authenticated signalling and session lifecycle.
4. Add WebRTC screen transport with visible MediaProjection consent.
5. Add individually requested data-sharing capabilities, each gated as described above.
6. Add revocation, session history, security tests, and physical-device QA.

A trusted pairing may remove repetitive identity setup; it must never bypass Android permission prompts or grant permanent access to private data.
