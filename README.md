# Wonder Remote Control

Consent-based Android remote support with separate Controller and Companion APKs.

## Security model

- Pairing requires a short-lived code displayed on the Companion and entered on the Controller.
- Screen capture starts only after the Companion user accepts Android's MediaProjection prompt.
- Location, camera, microphone, contacts, and other sensitive capabilities are not silently collected; each requires an explicit in-app action and Android permission.
- A persistent foreground notification indicates an active support session, with a visible Stop control.
- No stealth mode, hidden recording, background contact harvesting, or bypass of Android security controls.

This repository is the source project. CI builds installable APK artifacts. A successful build is not a substitute for device-level compatibility and security testing.
