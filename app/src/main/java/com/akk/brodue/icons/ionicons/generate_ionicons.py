#!/usr/bin/env python3
"""Generate Compose ImageVectors (IonIcons.kt) from Ionicons SVG sources.

Usage:
    python generate_ionicons.py <ionicons-src-svg-dir> <output-dir>

<ionicons-src-svg-dir> is the `src/svg` folder of a checkout of
https://github.com/ionic-team/ionicons (generated here from tag v8.1.1).
<output-dir> receives IonIcons.kt and IONICONS-LICENSE.txt.

Only the icons BroDue already uses are generated; add entries to ICONS to
extend the set. Everything generated lives in the single output folder so
the whole feature can be removed by deleting that folder.
"""
import re
import sys
import xml.etree.ElementTree as ET
from pathlib import Path

# (upstream svg name, Kotlin property name)
ICONS = [
    ("home", "Home"),
    ("home-outline", "HomeOutline"),
    ("file-tray-full", "FileTrayFull"),
    ("file-tray-full-outline", "FileTrayFullOutline"),
    ("close", "Close"),
    ("person", "Person"),
    ("person-circle-outline", "PersonCircleOutline"),
    ("chevron-expand", "ChevronExpand"),
    ("person-add", "PersonAdd"),
    ("settings", "Settings"),
    ("settings-outline", "SettingsOutline"),
    ("add", "Add"),
    ("eye-outline", "EyeOutline"),
    ("eye-off-outline", "EyeOffOutline"),
    ("reorder-two", "ReorderTwo"),
    ("trash", "Trash"),
    ("trash-outline", "TrashOutline"),
    ("sunny", "Sunny"),
    ("moon", "Moon"),
    ("contrast", "Contrast"),
    ("search", "Search"),
    ("color-palette", "ColorPalette"),
    ("refresh", "Refresh"),
    ("create", "Create"),
    ("create-outline", "CreateOutline"),
    ("calendar", "Calendar"),
    ("time", "Time"),
    ("information-circle-outline", "InformationCircleOutline"),
    ("arrow-down", "ArrowDown"),
    ("arrow-up", "ArrowUp"),
    ("call", "Call"),
    ("share-outline", "ShareOutline"),
    ("download-outline", "DownloadOutline"),
    ("pie-chart-outline", "PieChartOutline"),
    ("document-text-outline", "DocumentTextOutline"),
    ("document-outline", "DocumentOutline"),
    ("cloud-upload-outline", "CloudUploadOutline"),
    ("cloud-download-outline", "CloudDownloadOutline"),
    ("logo-github", "LogoGithub"),
    ("image-outline", "ImageOutline"),
    ("call-outline", "CallOutline"),
    ("archive-outline", "ArchiveOutline"),
    ("calendar-outline", "CalendarOutline"),
    ("time-outline", "TimeOutline"),
    ("ellipsis-vertical", "EllipsisVertical"),
    ("flask", "Flask"),
    ("link-outline", "LinkOutline"),
]

NUM_RE = re.compile(r"[-+]?(?:\d+\.?\d*|\.\d+)(?:[eE][-+]?\d+)?")


def fnum(v):
    s = f"{v:.3f}".rstrip("0").rstrip(".")
    if s in ("-0", ""):
        s = "0"
    if "." not in s:
        s += ".0"
    return s + "f"


class PathParser:
    """Char-stream SVG path parser emitting absolute Compose PathBuilder calls."""

    def __init__(self, d):
        self.s = d
        self.i = 0
        self.n = len(d)
        self.out = []
        self.x = self.y = 0.0
        self.sx = self.sy = 0.0
        self.pcx = self.pcy = None  # previous cubic control point
        self.pqx = self.pqy = None  # previous quad control point

    def skip(self):
        while self.i < self.n and self.s[self.i] in " ,\t\n\r":
            self.i += 1

    def num(self):
        self.skip()
        m = NUM_RE.match(self.s, self.i)
        if not m:
            raise ValueError(f"expected number at {self.i} in {self.s!r}")
        self.i = m.end()
        return float(m.group())

    def flag(self):
        self.skip()
        v = self.s[self.i] == "1"
        self.i += 1
        return v

    def parse(self):
        command = None
        first = True
        while True:
            self.skip()
            if self.i >= self.n:
                break
            ch = self.s[self.i]
            if ch.isalpha():
                command = ch
                self.i += 1
                first = True
                if command in "Zz":
                    self.out.append("close()")
                    self.x, self.y = self.sx, self.sy
                    command = None
                    self.pcx = self.pqx = None
                continue
            if command is None:
                raise ValueError(f"path data without command: {self.s!r}")
            rel = command.islower()
            cmd = command.upper()
            if cmd == "M":
                ax, ay = self.num(), self.num()
                if rel:
                    ax += self.x
                    ay += self.y
                if first:
                    self.out.append(f"moveTo({fnum(ax)}, {fnum(ay)})")
                    self.sx, self.sy = ax, ay
                    first = False
                else:
                    self.out.append(f"lineTo({fnum(ax)}, {fnum(ay)})")
                self.x, self.y = ax, ay
                self.pcx = self.pqx = None
            elif cmd == "L":
                ax, ay = self.num(), self.num()
                if rel:
                    ax += self.x
                    ay += self.y
                self.out.append(f"lineTo({fnum(ax)}, {fnum(ay)})")
                self.x, self.y = ax, ay
                self.pcx = self.pqx = None
            elif cmd == "H":
                v = self.num()
                nx = v + self.x if rel else v
                self.out.append(f"horizontalLineTo({fnum(nx)})")
                self.x = nx
                self.pcx = self.pqx = None
            elif cmd == "V":
                v = self.num()
                ny = v + self.y if rel else v
                self.out.append(f"verticalLineTo({fnum(ny)})")
                self.y = ny
                self.pcx = self.pqx = None
            elif cmd == "C":
                x1, y1, x2, y2, ex, ey = (self.num() for _ in range(6))
                if rel:
                    x1 += self.x; y1 += self.y; x2 += self.x; y2 += self.y; ex += self.x; ey += self.y
                self.out.append(
                    f"curveTo({fnum(x1)}, {fnum(y1)}, {fnum(x2)}, {fnum(y2)}, {fnum(ex)}, {fnum(ey)})"
                )
                self.pcx, self.pcy = x2, y2
                self.pqx = None
                self.x, self.y = ex, ey
            elif cmd == "S":
                x2, y2, ex, ey = (self.num() for _ in range(4))
                if rel:
                    x2 += self.x; y2 += self.y; ex += self.x; ey += self.y
                self.out.append(f"reflectiveCurveTo({fnum(x2)}, {fnum(y2)}, {fnum(ex)}, {fnum(ey)})")
                self.pcx, self.pcy = x2, y2
                self.pqx = None
                self.x, self.y = ex, ey
            elif cmd == "Q":
                x1, y1, ex, ey = (self.num() for _ in range(4))
                if rel:
                    x1 += self.x; y1 += self.y; ex += self.x; ey += self.y
                self.out.append(f"quadTo({fnum(x1)}, {fnum(y1)}, {fnum(ex)}, {fnum(ey)})")
                self.pqx, self.pqy = x1, y1
                self.pcx = None
                self.x, self.y = ex, ey
            elif cmd == "T":
                ex, ey = self.num(), self.num()
                if rel:
                    ex += self.x; ey += self.y
                self.out.append(f"reflectiveQuadTo({fnum(ex)}, {fnum(ey)})")
                self.pqx, self.pqy = ex, ey
                self.pcx = None
                self.x, self.y = ex, ey
            elif cmd == "A":
                rx, ry, rot = self.num(), self.num(), self.num()
                large, sweep = self.flag(), self.flag()
                ex, ey = self.num(), self.num()
                if rel:
                    ex += self.x; ey += self.y
                self.out.append(
                    f"arcTo({fnum(rx)}, {fnum(ry)}, {fnum(rot)}, "
                    f"{'true' if large else 'false'}, {'true' if sweep else 'false'}, {fnum(ex)}, {fnum(ey)})"
                )
                self.x, self.y = ex, ey
                self.pcx = self.pqx = None
            else:
                raise ValueError(f"unsupported path command {command!r}")
        return self.out


def element_props(el):
    props = dict(el.attrib)
    style = props.pop("style", "")
    for part in style.split(";"):
        if ":" in part:
            k, v = part.split(":", 1)
            props[k.strip()] = v.strip()
    return props


def path_block(el, indent):
    tag = el.tag.split("}")[-1]
    props = element_props(el)
    fill = props.get("fill")  # None means SVG default (black)
    stroke = props.get("stroke")  # None means SVG default (none)
    has_fill = fill != "none"
    has_stroke = stroke is not None and stroke != "none"
    if not has_fill and not has_stroke:
        return []

    if tag == "path":
        commands = PathParser(el.attrib["d"]).parse()
    elif tag == "line":
        x1, y1, x2, y2 = (float(el.attrib[a]) for a in ("x1", "y1", "x2", "y2"))
        commands = [f"moveTo({fnum(x1)}, {fnum(y1)})", f"lineTo({fnum(x2)}, {fnum(y2)})"]
    elif tag in ("polyline", "polygon"):
        nums = [float(v) for v in NUM_RE.findall(el.attrib["points"])]
        pts = list(zip(nums[0::2], nums[1::2]))
        commands = [f"moveTo({fnum(pts[0][0])}, {fnum(pts[0][1])})"]
        commands += [f"lineTo({fnum(px)}, {fnum(py)})" for px, py in pts[1:]]
        if tag == "polygon":
            commands.append("close()")
    elif tag == "circle":
        cx, cy, r = float(el.attrib["cx"]), float(el.attrib["cy"]), float(el.attrib["r"])
        commands = [
            f"moveTo({fnum(cx - r)}, {fnum(cy)})",
            f"arcTo({fnum(r)}, {fnum(r)}, 0.0f, false, true, {fnum(cx + r)}, {fnum(cy)})",
            f"arcTo({fnum(r)}, {fnum(r)}, 0.0f, false, true, {fnum(cx - r)}, {fnum(cy)})",
            "close()",
        ]
    elif tag == "rect":
        x, y = float(el.attrib["x"]), float(el.attrib["y"])
        w, h = float(el.attrib["width"]), float(el.attrib["height"])
        rx = float(el.attrib.get("rx", 0))
        ry = float(el.attrib.get("ry", rx))
        if rx == 0 and ry == 0:
            commands = [
                f"moveTo({fnum(x)}, {fnum(y)})",
                f"horizontalLineTo({fnum(x + w)})",
                f"verticalLineTo({fnum(y + h)})",
                f"horizontalLineTo({fnum(x)})",
                "close()",
            ]
        else:
            commands = [
                f"moveTo({fnum(x + rx)}, {fnum(y)})",
                f"horizontalLineTo({fnum(x + w - rx)})",
                f"arcTo({fnum(rx)}, {fnum(ry)}, 0.0f, false, true, {fnum(x + w)}, {fnum(y + ry)})",
                f"verticalLineTo({fnum(y + h - ry)})",
                f"arcTo({fnum(rx)}, {fnum(ry)}, 0.0f, false, true, {fnum(x + w - rx)}, {fnum(y + h)})",
                f"horizontalLineTo({fnum(x + rx)})",
                f"arcTo({fnum(rx)}, {fnum(ry)}, 0.0f, false, true, {fnum(x)}, {fnum(y + h - ry)})",
                f"verticalLineTo({fnum(y + ry)})",
                f"arcTo({fnum(rx)}, {fnum(ry)}, 0.0f, false, true, {fnum(x + rx)}, {fnum(y)})",
                "close()",
            ]
    else:
        raise ValueError(f"unsupported SVG element {tag!r}")

    cap = props.get("stroke-linecap", "butt")
    join = props.get("stroke-linejoin", "miter")
    cap_name = {"round": "StrokeCap.Round", "square": "StrokeCap.Square"}.get(cap, "StrokeCap.Butt")
    join_name = {"round": "StrokeJoin.Round", "bevel": "StrokeJoin.Bevel"}.get(join, "StrokeJoin.Miter")
    width = float(props.get("stroke-width", "1").replace("px", ""))
    if has_stroke:
        params = [
            f"fill = {'SolidColor(Color.Black)' if has_fill else 'null'}",
            "fillAlpha = 1f",
            "stroke = SolidColor(Color.Black)",
            "strokeAlpha = 1f",
            f"strokeLineWidth = {fnum(width)}",
            f"strokeLineCap = {cap_name}",
            f"strokeLineJoin = {join_name}",
            "strokeLineMiter = 1f",
            "pathFillType = PathFillType.Companion.NonZero",
        ]
    else:
        params = [
            "fill = SolidColor(Color.Black)",
            "fillAlpha = 1f",
            "stroke = null",
            "strokeAlpha = 1f",
            "strokeLineWidth = 1f",
            "strokeLineCap = StrokeCap.Butt",
            "strokeLineJoin = StrokeJoin.Bevel",
            "strokeLineMiter = 1f",
            "pathFillType = PathFillType.Companion.NonZero",
        ]
    pad = " " * indent
    lines = [f"{pad}path("]
    lines += [f"{pad}  {p}," for p in params[:-1]]
    lines.append(f"{pad}  {params[-1]},")
    lines.append(f"{pad}) {{")
    lines += [f"{pad}  {c}" for c in commands]
    lines.append(f"{pad}}}")
    return lines


def icon_block(svg_name, kotlin_name, svg_dir):
    root = ET.parse(svg_dir / f"{svg_name}.svg").getroot()
    body = []
    for el in root:
        body += path_block(el, indent=10)
    joined = "\n".join(body)
    return (
        f"    val {kotlin_name}: ImageVector by lazy {{\n"
        f"        ImageVector.Builder(\n"
        f'            name = "{kotlin_name}",\n'
        f"            defaultWidth = 24.dp,\n"
        f"            defaultHeight = 24.dp,\n"
        f"            viewportWidth = 512f,\n"
        f"            viewportHeight = 512f,\n"
        f"        )\n"
        f"            .apply {{\n"
        f"{joined}\n"
        f"            }}\n"
        f"            .build()\n"
        f"    }}\n"
    )


HEADER = '''// Ionicons icons converted to Compose ImageVectors from the upstream SVG
// sources (ionic-team/ionicons, tag v8.1.1). Ionicons is MIT licensed by
// Ionic; see IONICONS-LICENSE.txt next to this file. This folder is
// self-contained: deleting it removes the whole Ionicons addition, and
// nothing outside this folder references it. Regenerate with
// generate_ionicons.py in this folder.

package com.akk.brodue.icons.ionicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Direct Ionicons [ImageVector]s, mirroring the upstream icon names
 * (filled by default, `*Outline` for the outline variants). Use with the
 * regular Compose `Icon`/`Image`, tinting and sizing as usual; these do
 * not participate in mochi's icon morph animations.
 */
object IonIcons {
'''

LICENSE_HEADER = """Ionicons icons in this folder are from https://github.com/ionic-team/ionicons
(source tag v8.1.1, src/svg), converted to Compose ImageVectors.
The brand (logo-*) icons are not included.

"""


def main():
    svg_dir = Path(sys.argv[1])
    out_dir = Path(sys.argv[2])
    out_dir.mkdir(parents=True, exist_ok=True)
    blocks = [icon_block(svg, kotlin, svg_dir) for svg, kotlin in ICONS]
    content = HEADER + "\n".join(blocks) + "}\n"
    (out_dir / "IonIcons.kt").write_text(content, encoding="utf-8")
    license_src = svg_dir.parent.parent / "LICENSE"
    mit = license_src.read_text(encoding="utf-8") if license_src.exists() else ""
    (out_dir / "IONICONS-LICENSE.txt").write_text(LICENSE_HEADER + mit, encoding="utf-8")
    print(f"wrote {out_dir / 'IonIcons.kt'} with {len(blocks)} icons")


if __name__ == "__main__":
    main()
