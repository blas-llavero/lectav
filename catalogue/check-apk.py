"""Compare every packaged catalogue asset with its reviewed build input."""
from pathlib import Path
from sys import argv
from zipfile import ZipFile

root = Path("app/build/reviewedAssets")
with ZipFile(argv[1]) as apk:
    expected = {"assets/" + p.relative_to(root).as_posix(): p
                for p in root.rglob("*") if p.is_file()}
    if not {"assets/territories.json", "assets/catalogue-notices.txt"} <= expected.keys():
        raise ValueError("Missing catalogue or attribution")
    names = apk.namelist()
    if len(set(names)) != len(names):
        raise ValueError("Duplicate APK entry")
    for name in names:
        if name.startswith("assets/") and name not in expected:
            # AndroidX and other runtime libraries can supply non-catalogue assets.
            if name.startswith(("assets/packs/", "assets/geo/")) or name.lower().endswith((".json", ".tsv", ".csv")):
                raise ValueError(name)
        if name.endswith(".dex"):
            code = apk.read(name)
            for marker in (b"lectav_pack_files", b"lectav_country_packs", b"lectav_regional_catalogues",
                           b"catalogue-ES-CT-", b"raw.githubusercontent.com/blas-llavero/lectav/main/catalogue"):
                if marker in code:
                    raise ValueError(marker)
    for name, path in expected.items():
        if apk.read(name) != path.read_bytes():
            raise ValueError(name)
    print("Verified", len(expected), "assets. No historical packs or cache keys.")
