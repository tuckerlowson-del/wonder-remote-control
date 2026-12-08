# Product implementation status

## Initial source milestone
- [x] Separate Controller and Companion APK variants from one Android project.
- [x] Android 8.0+ baseline (minSdk 26).
- [x] Companion-side user acknowledgement before requesting Android MediaProjection approval.
- [x] Foreground media-projection service and persistent notification.
- [x] GitHub Actions build pipeline for both APK variants.

## Not yet implemented
- [ ] Authenticated internet pairing and device registry.
- [ ] WebRTC screen-video transport and TURN fallback.
- [ ] Remote input (must be separately consented to and visibly enabled).
- [ ] Explicit, per-session sharing flows for location, contacts, camera, and microphone.
- [ ] Session audit log, revocation, key rotation, and security review.
- [ ] Signed release builds and physical-device QA.

The initial UI intentionally does not claim to connect or stream. Do not distribute it as a finished remote-support product until the remaining items are implemented and tested.
