# Ownership & Authenticity

**PrintReady Studio** is an original Android application designed and built by
**saitsuer** ([github.com/saitsuer](https://github.com/saitsuer)).

Copyright © 2026 saitsuer. All rights reserved. See [LICENSE](LICENSE).

## Authorship signature

Every published release of PrintReady Studio is signed with the author's
private upload key. The corresponding certificate fingerprint is:

```text
SHA-256
62:29:3C:07:80:AC:5E:AA:77:20:9A:71:A6:65:89:CF:31:48:F8:49:BC:F2:E0:D3:61:97:AB:C4:F3:F0:9C:1D

SHA-1
66:E7:DE:11:34:64:8E:44:53:59:F0:1A:9D:7F:D0:45:13:C7:13:CC
```

Certificate subject:

```text
CN=PrintReady Studio, OU=Mobile, O=saitsuer, C=US
```

This fingerprint is embedded in every legitimately published build. Any copy
of this application that does not carry this signature is not an authentic
release, and any redistribution of it is unauthorised.

The private signing key is held solely by the author and is **not** present in
this repository or in any published artifact.

## What is in this repository

This is a **partial, non-buildable excerpt** of the application, published so
that the engineering can be reviewed. It deliberately omits the user
interface, the PDF rendering engine, the template library, the persistence
layer, the build configuration, and all application assets.

It cannot be compiled, packaged, or run. No APK or AAB is distributed here.

The complete source is kept in a private repository.

## Third-party components

The full application depends on open-source libraries including AndroidX,
Jetpack Compose, Hilt, Room, kotlinx.serialization, and ZXing Core, each used
under its own license. Those licenses apply to those libraries only and do not
extend any rights over the code in this repository.
