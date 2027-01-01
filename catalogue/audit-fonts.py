# SPDX-License-Identifier: GPL-3.0-or-later
"""Offline historical comparison only. Requires fontTools and Brotli.
Usage: python catalogue/audit-fonts.py reference.apk [older.apk ...]
This does not replace check-apk.py or authorize redistribution.
"""
import hashlib
import io
import json
import sys
from pathlib import Path
from zipfile import ZipFile

from fontTools.ttLib import TTFont


def require(condition, reason):
    if not condition:
        raise ValueError(reason)


pins = json.loads(Path("catalogue/release-pins.json").read_text())
katex = {p.removeprefix("app/src/main/"): h for p, h in pins.items()
         if p.startswith("app/src/main/assets/math/fonts/")}
require(len(katex) == 60, "Review KaTeX inventory")
sans = "assets/com/tom_roush/pdfbox/resources/ttf/LiberationSans-Regular.ttf"
notice = "assets/licenses/OFL.txt"


def audit(path, reference):
    with ZipFile(path) as apk:
        names = apk.namelist()
        require(len(names) == len(set(names)), "Duplicate entry")
        fonts = {n for n in names if n.lower().endswith((".ttf", ".woff", ".woff2", ".otf", ".ttc"))}
        require(fonts == set(katex) | {sans}, "Unexpected font inventory")
        if notice in names:
            require(hashlib.sha256(apk.read(notice)).hexdigest() == pins["app/src/main/" + notice],
                    "Different OFL notice")
        else:
            require(reference is not None, "Missing reference OFL notice")
        hashes = {}
        for name in sorted(fonts):
            data = apk.read(name)
            digest = hashlib.sha256(data).hexdigest()
            hashes[name] = digest
            if name == sans:
                require(digest == "76d04c18ea243f426b7de1f3ad208e927008f961dc5945e5aad352d0dfde8ee8",
                        "Different Liberation Sans font")
            if name in katex:
                require(digest == katex[name], "Different KaTeX font")
            with TTFont(io.BytesIO(data)) as font:
                rights, license_text, url = (font["name"].getDebugName(i) or "" for i in (0, 13, 14))
            owners = ("Google Corporation", "Red Hat") if name == sans else ("Design Science", "Khan Academy")
            require(all(owner in rights for owner in owners), "Check copyright " + name)
            require("SIL Open Font License, Version 1.1" in license_text and
                    url == "http://scripts.sil.org/OFL", "Check OFL " + name)
            if name in katex:
                family = Path(name).stem.split("-")[0]
                require("Reserved Font Name " + family + "." in license_text, "Check reserved name " + name)
        require(reference is None or hashes == reference, "Font bytes differ from reference")
        print(Path(path).name, len(hashes), "OFL.txt present" if notice in names else "embedded notices only",
              "LiberationSans SHA256", hashes[sans])
        return hashes


if __name__ == "__main__":
    if len(sys.argv) < 2:
        raise SystemExit(__doc__)
    baseline = audit(sys.argv[1], None)
    for older in sys.argv[2:]:
        audit(older, baseline)
