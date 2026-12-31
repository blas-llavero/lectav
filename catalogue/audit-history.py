# SPDX-License-Identifier: GPL-3.0-or-later
"""Compare local catalogue snapshots against a checked APK, without extracting files.
Usage: python catalogue/audit-history.py reference.apk historical.apk [...]
Read-only diagnostic, not a release gate or signature verification.
"""
import hashlib
import io
import json
import sys
from pathlib import Path
from zipfile import ZipFile


def inventory(archive, paths):
    digest = hashlib.sha256()
    for path in sorted(paths):
        checksum = hashlib.sha256(archive.read(path)).hexdigest()
        digest.update(f"{path} {checksum}\n".encode())
    return digest.hexdigest()


def unique(archive):
    if len(archive.namelist()) != len(set(archive.namelist())):
        raise ValueError("Duplicate archive entry")


def snapshot(path):
    with ZipFile(path) as apk:
        unique(apk)
        data = "assets/territories.json"
        notice = "assets/catalogue-notices.txt"
        speech = "assets/lectav-voices.zip"
        rows = {}
        notices = apk.read(notice).decode()
        missing = 0
        for area, pack in json.loads(apk.read(data)).items():
            for row in pack["courses"]:
                key = (area, row[1])
                if key in rows:
                    raise ValueError("Duplicate course identifier")
                rows[key] = row
                missing += row[3] not in notices
        fixed = [n for n in apk.namelist() if n not in (data, notice, speech)
                 and (n.startswith("assets/") or n.endswith(".so"))]
        with ZipFile(io.BytesIO(apk.read(speech))) as voices:
            unique(voices)
            voice_hash = inventory(voices, voices.namelist())
        return rows, missing, inventory(apk, fixed), voice_hash


if __name__ == "__main__":
    if len(sys.argv) < 3:
        sys.exit("Supply the checked reference APK first and at least one historical APK")
    reference, missing, baseline, voice = snapshot(sys.argv[1])
    if missing:
        sys.exit("Reference has missing source URLs")
    print("Reference voice inventory", voice)
    print("File | rows | absent or changed | URL missing | same fixed files | voice inventory")
    for filename in sys.argv[2:]:
        rows, missing, fixed, voice = snapshot(filename)
        changed = sum(row != reference.get(key) for key, row in rows.items())
        print(Path(filename).name, len(rows), changed, missing, fixed == baseline, voice, sep=" | ")
