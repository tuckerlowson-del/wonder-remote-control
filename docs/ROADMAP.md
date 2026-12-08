# Product implementation status

## Initial source milestone
- [x] Separate Controller and Companion APK variants from one Android project.
- [x] Android 8.0+ baseline (minSdk 26).
- [x] Companion-side user acknowledgement before requesting Android MediaProjection approval.
- [x] Foreground media-projection service and persistent notification.
- [x] GitHub Actions build pipeline for both APK variants.

## Phase 2 design
- [x] Define trusted-device pairing without permanent blanket data access.
- [x] Define Tailscale and standard-internet connection modes.
- [x] Define visible, per-session consent requirements for screen, contacts, location, camera, microphone, files, and remote input.
- [ ] Implement authenticated pairing and revocable device registry.
- [ ] Implement Tailscale direct connection and standard-internet signalling.
- [ ] Implement WebRTC screen-video transport and TURN fallback.
- [ ] Implement per-session capability requests and sharing.
- [ ] Implement session history, key rotation, security review, and physical-device QA.

## Release requirements
- [ ] Signed release builds.
- [ ] Android 14+ device testing for permission and foreground-service behavior.
- [ ] Verify disconnect, local stop, and device revocation.
- [ ] Do not publish as a finished remote-support product until the remaining implementation and tests pass.

The initial UI does not yet connect or stream. Phase 2 design is documented in docs/PHASE_2_DESIGN.md. Trusted pairing may reduce repeated identity setup; it must not bypass Android permissions or grant permanent access to private data.
