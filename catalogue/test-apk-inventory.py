"""Run after release-assets.mjs with a real APK. Never edit the original."""
import io
import subprocess
import sys
import tempfile
import warnings
from pathlib import Path
from zipfile import ZipFile


def check(path, error=None):
    run = subprocess.run([sys.executable, "catalogue/check-apk.py", path],
                         capture_output=True, text=True)
    if error is None:
        run.check_returncode()
    elif not run.returncode or not run.stderr.rstrip().endswith("ValueError: " + error):
        raise AssertionError((error, run.stderr))


source = Path(sys.argv[1])
check(source)
voice = "assets/lectav-voices.zip"
with tempfile.TemporaryDirectory() as folder, ZipFile(source) as apk:
    target = Path(folder) / "test.apk"
    for case, reason in [
        ("extra", "Unexpected runtime asset inventory"),
        ("notice", "Unexpected runtime asset inventory"),
        ("hidden", "Unexpected voice inventory"),
        ("changed", "Unexpected voice inventory"),
        ("duplicate", "Duplicate voice entry"),
    ]:
        with ZipFile(target, "w") as out:
            for name in apk.namelist():
                data = apk.read(name)
                if name == "assets/lectav-espeak-license.txt" and case == "notice":
                    data += b"!"
                if name == voice and case in {"hidden", "changed", "duplicate"}:
                    buf = io.BytesIO()
                    with ZipFile(io.BytesIO(data)) as original, ZipFile(buf, "w") as modified:
                        first = next(n for n in original.namelist() if not n.endswith("/"))
                        for n in original.namelist():
                            suffix = b"!" if n == first and case == "changed" else b""
                            modified.writestr(n, original.read(n) + suffix)
                        if case == "hidden":
                            modified.writestr("extra.db", b"test")
                        if case == "duplicate":
                            with warnings.catch_warnings():
                                warnings.simplefilter("ignore", UserWarning)
                                modified.writestr(first, original.read(first))
                    data = buf.getvalue()
                out.writestr(name, data)
            if case == "extra":
                out.writestr("assets/extra.sqlite", b"test")
        check(target, reason)
print("APK passed and five invalid inventories rejected.")
