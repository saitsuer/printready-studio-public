# Template Format

Templates are JSON files under `app/src/main/assets/templates/`, listed in
`templates_index.json`. They deserialize into
`domain/model/Template.kt` (kotlinx.serialization, snake_case enum names).

## Top level

| Field | Type | Notes |
|---|---|---|
| `modelVersion` | int | schema version, currently 1 |
| `id` | string | unique, stable |
| `name` | string | display name |
| `category` | enum | `business_cards`, `cards_invitations`, `labels_tags`, `small_business_tools` |
| `subtype` / `subtypeName` | string | machine id / display label |
| `widthInches` / `heightInches` | double | trimmed physical size (folded cards: folded size) |
| `orientation` | enum | `landscape` / `portrait` |
| `productKind` | enum | `card`, `flat_card`, `folded_card`, `label` |
| `productShape` | enum | `rectangle`, `round` |
| `supportedSidedModes` | array | `single`, `double` |
| `defaultSidedMode` | enum | |
| `galleryPreview` | string | drawable resource name |
| `panels` | array | see below |
| `printing` | object | `defaultGrid {columns, rows}`, `supportsDuplex`, `bleedInches`, `safeMarginInches`, `cropMarks` |
| `sampleContent` | map | binding → sample value |
| `sampleServices` | array | sample services list |

## Panels

`side`: `front`, `back`, `inside_left`, `inside_right` (folded cards use
all four). `backgroundColor`: hex. `elements`: array of design elements.

## Elements

Common: `id`, `type` (`text`, `image`, `shape`, `qr`, `contactRow`,
`servicesList`), normalized `x`,`y`,`w`,`h` (0..1 of trimmed size),
`rotation` (deg), `z`, `editable`, `locked`, `binding`.

Type payloads:

- `text` + `textStyle {fontFamily(sans|serif|mono|condensed), fontSizePt,
  bold, italic, color, alignment(start|center|end), letterSpacingPt,
  lineSpacing, autoFit}`
- `image {source, scaleMode(fit|cover), opacity, cornerRadiusFraction}` —
  source prefixes: `res:`, `file:`, `asset:`
- `shape {kind(rectangle|line|ellipse), fillColor, strokeColor,
  strokeWidthPt, cornerRadiusPt}`
- `qr {value, contentType(url|phone|email|text|vcard), foregroundColor,
  backgroundColor}`
- `contactRow {icon(phone|email|website|location|linkedin|whatsapp|calendar),
  iconColor, iconBackground}` + `text` + `textStyle`
- `servicesList {items, columns(1|2), bulletColor}` + `textStyle`

## Bindings

Well-known keys (see `Bindings`): `personName`, `jobTitle`, `companyName`,
`tagline`, `phone`, `email`, `website`, `address`, `services`, `logo`,
`qrValue`, plus event/label keys (`eventName`, `eventDate`, `headline`,
`message`, `offer`, `serial`, …). At project creation `ProjectFactory`
fills bound elements from the Brand Profile or the setup form; sample
values come from `sampleContent`.

Validation happens in `TemplateRepository`; broken templates are reported
by file name and skipped instead of crashing.
