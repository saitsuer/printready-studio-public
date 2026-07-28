# Print Engine

## Pipeline

```text
ProjectDocument
   └─ PdfComposer.plan()      → PagePlan list + warnings (pure math)
   └─ PdfComposer.compose()   → android.graphics.pdf.PdfDocument
        └─ drawPage()         → SheetLayout cells + DuplexTransform
             └─ PanelRenderer.draw()  → vector text/shapes/QR + raster images
PdfExportService
   ├─ exportToCache()  → cache/shared_pdfs/<name>.pdf (share, preview)
   ├─ exportToUri()    → SAF CreateDocument stream (save)
   └─ renderPreviewPages() → PdfRenderer bitmaps (print preview UI)
PrintShareHelper
   ├─ print()  → PrintManager + ProjectPrintDocumentAdapter
   └─ share()  → FileProvider content URI + ACTION_SEND
```

## Units

- 1 inch = 72 PDF points = 25.4 mm (`Units.kt`, unit tested).
- Everything is laid out in points; preview bitmaps only scale for display.

## Page composition

- Cards (`card`, `flat_card`): single centered item or fixed grid
  (2×5 for 3.5×2 in cards), centered with equal outer margins; quantity
  spills onto extra sheets.
- Labels (`label`): `SheetLayout.autoGrid` computes columns/rows from the
  page size, printer margin (0.25 in) and gutters (1/16 in), continues to
  extra pages, and clips round labels to circles.
- Folded cards (`folded_card`): page 1 outside = back cover | front cover,
  page 2 inside = inside left | inside right, with fold tick marks.

## Marks and bleed

- Crop marks: 10 pt lines starting `bleed + 2 pt` outside each trim corner.
- Bleed: 0.125 in; the panel background extends into the bleed area and is
  clipped to trim+bleed.
- Safe margin: 0.125 in (editor overlay + text-near-trim warning).

## Calibration

`CalibrationPdfBuilder` draws a 0.5-in reference frame plus cm/inch rulers.
User-measured offsets (mm) are stored in DataStore and applied as a page
translation; on back pages the mirrored axis is inverted
(`DuplexTransform.calibrationOffset`).

## Cancellation & threading

`PdfComposer.compose` checks `coroutineContext.ensureActive()` between
pages; all export work runs on the IO dispatcher; preview regeneration is
debounced and cancels the previous job.
