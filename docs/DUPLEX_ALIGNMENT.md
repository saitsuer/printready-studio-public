# Duplex Alignment

## The rule

Page 2 (backs) is authored so it reads upright **after** the selected
flip. A back item must land exactly behind its front counterpart, so its
page-2 position mirrors the front position across the flip axis:

- **Long-edge flip** (book style, portrait sheets):
  `x_back = pageWidth − x_front − itemWidth`, `y` unchanged, no rotation.
- **Short-edge flip** (calendar style):
  `y_back = pageHeight − y_front − itemHeight`, `x` unchanged, no rotation.

Implemented in `core/geometry/DuplexTransform.kt`.

## Proof by test

`DuplexTransformTest.longEdgeBackCellsPhysicallyAlignWithFrontCells`
mirrors the generated back cells *back* through the physical flip and
asserts they coincide with the front cells (and symmetrically for
short-edge). Card size is asserted unchanged.

## Calibration on back pages

If a printer shifts content by (dx, dy), the shift moves with the paper.
After a long-edge flip the horizontal axis is mirrored, so the user's
horizontal offset must be applied with the opposite sign on back pages
(vertical for short-edge). See `DuplexTransform.calibrationOffset`,
covered by unit tests.

## Manual duplex

The Print Setup screen shows the supplied duplex illustration and
step-by-step instructions per flip mode (printed side orientation,
leading edge, flip edge), plus the advice to test with a marked plain
sheet. The chosen flip and calibration persist in DataStore.
