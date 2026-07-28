<div align="center">

<img src="screenshots/app_icon.png" width="120" alt="PrintReady Studio icon">

# PrintReady Studio

**Design. Print. Cut. Done.**

A native Android app for creating physical print products — business cards,
greeting cards, invitations, labels and small-business cards — and exporting
them as print-ready PDFs at their **exact physical dimensions**.

`Kotlin` · `Jetpack Compose` · `Material 3` · `Hilt` · `Room` · `PdfDocument`

© 2026 saitsuer · All rights reserved · [Proprietary license](LICENSE)

</div>

---

> [!IMPORTANT]
> **This repository is a partial, non-buildable excerpt.** It contains selected
> pure-Kotlin logic, tests and design documentation so the engineering can be
> reviewed. The UI, PDF engine, template library, persistence layer and build
> configuration are **not** included, and no APK or AAB is distributed.
> The complete source is private. See [NOTICE.md](NOTICE.md) for authorship and
> [LICENSE](LICENSE) for terms — this is **not** open source.

## The problem

Generic design apps produce images. Printing an image gives you a card that is
"about right" — slightly scaled, slightly off, unusable as an actual business
card. PrintReady Studio treats physical size as the primary constraint: a
3.5 × 2 inch card measures 3.5 × 2 inches on paper, every time, on US Letter or
A4, with correct crop marks, bleed and duplex alignment.

## Screenshots

| Home | Template gallery | Project setup | Content form |
|:---:|:---:|:---:|:---:|
| ![Home](screenshots/01_home.png) | ![Gallery](screenshots/02_template_gallery.png) | ![Setup](screenshots/03_new_project_form.png) | ![Form](screenshots/04_details_form.png) |

## Features

**Four product categories, 13 built-in templates**
Business cards (3.5 × 2 in, single or double sided), flat and folded 5 × 7
greeting cards and invitations, address/product/round labels and gift tags,
plus loyalty punch cards, appointment cards and gift certificates.

**Form-first editing**
Non-technical users fill in a form and get a finished card. An optional
advanced Compose canvas editor adds drag, resize, 15° rotation, z-ordering,
snapping, undo/redo and safe-area / trim / bleed overlays for anyone who wants
manual control.

**Exact-size print output**
A native `PdfDocument` + `Canvas` renderer draws vector text, shapes, crop
marks, fold guides and QR codes directly to the PDF page — never a screenshot
of the UI. Full-sheet layouts default to the maximum number of items that fit
one page. Printer calibration offsets correct for real-world tray drift.

**Correct duplex alignment**
Back pages are transformed for long-edge or short-edge flip so that front and
back line up after the paper is turned over — the part most DIY print tools get
wrong.

**Offline and private**
No account, no network permission, no analytics. Projects never leave the
device.

## Architecture

```text
UI (Compose, Material 3)
  └─ ViewModel (StateFlow, unidirectional data flow)
       └─ Repository
            ├─ Room            projects, brand profile
            ├─ DataStore       print defaults, calibration
            └─ App storage     imported logos/photos
Shared core (pure Kotlin, no Android dependencies)
  ├─ units      inches / millimetres / PDF points
  ├─ geometry   sheet layout, duplex transforms, panel ordering
  └─ render     design model consumed by BOTH the Compose preview
                and the PDF Canvas renderer
```

The same normalized design model (coordinates in `0.0–1.0`) drives on-screen
rendering and PDF output, so what the user sees is what the printer produces.

## Code in this repository

The included excerpt is the **shared geometry core** — the part that has no
Android dependencies and is therefore fully unit-testable:

| Path | What it does |
|---|---|
| [`code/units/Units.kt`](code/units/Units.kt) | Conversions between inches, millimetres and PDF points |
| [`code/units/PageSpec.kt`](code/units/PageSpec.kt) | US Letter and A4 page dimensions |
| [`code/geometry/SheetLayout.kt`](code/geometry/SheetLayout.kt) | Centred fixed grids, max-fit grid calculation, multi-page auto layout |
| [`code/geometry/DuplexTransform.kt`](code/geometry/DuplexTransform.kt) | Back-page mirroring for long-edge / short-edge flip, calibration offsets |
| [`code/geometry/FoldedCardLayout.kt`](code/geometry/FoldedCardLayout.kt) | Outside/inside panel ordering for folded cards |
| [`code/geometry/ServicesColumns.kt`](code/geometry/ServicesColumns.kt) | One/two-column distribution for the services list |
| [`code/geometry/Geometry.kt`](code/geometry/Geometry.kt) | Rect/point primitives in PDF space |
| [`code/tests/`](code/tests) | The unit tests covering all of the above |

These files are provided as reading material. They are not wired to a build
system here and will not compile on their own.

## Design documentation

- [Print engine](docs/PRINT_ENGINE.md) — how exact physical sizing, bleed and
  crop marks are produced
- [Template format](docs/TEMPLATE_FORMAT.md) — the JSON schema behind
  data-driven templates
- [Duplex alignment](docs/DUPLEX_ALIGNMENT.md) — the front/back transform maths

## Tech stack

Kotlin · Jetpack Compose · Material 3 · Navigation Compose · Hilt · Room ·
DataStore · kotlinx.serialization · Coroutines/Flow · ZXing Core ·
Android Print Framework · `PdfDocument` / `PdfRenderer` · Storage Access
Framework · FileProvider

`minSdk 24` · `targetSdk 35` · AGP 8.6.1 · JDK 17

---

<div align="center">

**PrintReady Studio** © 2026 saitsuer — All rights reserved.
Release signing certificate SHA-256 `62:29:3C:07…F3:F0:9C:1D`
([full fingerprint](NOTICE.md))

</div>
