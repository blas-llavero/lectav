"""Run after release-assets.mjs with a real APK. Never edit the original."""
import io
import shutil
import subprocess
import sys
import tempfile
import warnings
from pathlib import Path
from zipfile import ZipFile


def check(path, error=None, cwd=None):
    run = subprocess.run([sys.executable, "catalogue/check-apk.py", path],
                         cwd=cwd, capture_output=True, text=True)
    if error is None:
        run.check_returncode()
    elif not run.returncode or not run.stderr.rstrip().endswith("ValueError: " + error):
        raise AssertionError((error, run.stderr))


source = Path(sys.argv[1])
check(source)
voice = "assets/lectav-voices.zip"
browser = "META-INF/androidx.browser_browser.version"
arch = "META-INF/androidx.arch.core_core-runtime.version"
with tempfile.TemporaryDirectory() as folder, ZipFile(source) as apk:
    target = Path(folder) / "test.apk"
    # Simulate the same extra file in staging and the APK, then staging drift.
    stage = Path("app/build/reviewedAssets")
    work = Path(folder)
    (work / "catalogue").mkdir()
    for item in ("check-apk.py", "release-pins.json"):
        shutil.copyfile(Path("catalogue") / item, work / "catalogue" / item)
    shutil.copytree(stage, work / stage)
    extra = work / stage / "extra.sqlite"
    for case, reason in [
        ("afm", "Missing PDFBox attribution: PDFBox-LICENSE.txt"),
        ("font", "Incorrect PDFBox attribution: OFL.txt"),
        ("missing-marker", "Unexpected AndroidX marker inventory"),
        ("extra-marker", "Unexpected AndroidX marker inventory"),
        ("version", "AndroidX notice mismatch: " + browser),
        ("arch", "Unexpected Arch Core marker"),
        ("extra", "Unexpected runtime asset inventory"),
        ("notice", "Unexpected runtime asset inventory"),
        ("hidden", "Unexpected voice inventory"),
        ("changed", "Unexpected voice inventory"),
        ("duplicate", "Duplicate voice entry"),
    ]:
        with ZipFile(target, "w") as out:
            for name in apk.namelist():
                if case == "afm" and name == "assets/licenses/PDFBox-LICENSE.txt":
                    continue
                if case == "missing-marker" and name == browser:
                    continue
                data = apk.read(name)
                if case == "font" and name == "assets/licenses/OFL.txt":
                    data = data.replace(b"Liberation Sans", b"")
                if (case == "version" and name == browser) or (case == "arch" and name == arch):
                    data = b"0.0.0\n"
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
            if case == "extra-marker":
                out.writestr("META-INF/androidx.unreviewed_test.version", b"1.0.0\n")
        check(target, reason)
        if case == "extra":
            extra.write_bytes(b"test")
            check(target, "Unexpected reviewed asset inventory", work)
            extra.unlink()
        if case == "notice":
            link = work / stage / "alias.txt"
            link.symlink_to("UNICODE-LICENSE.txt")
            check(target, "Invalid reviewed asset type", work)
            link.unlink()
            notice = work / stage / "UNICODE-LICENSE.txt"
            notice.write_bytes(notice.read_bytes() + b"!")
            check(target, "Reviewed asset checksum mismatch", work)
            shutil.copyfile(stage / notice.name, notice)
print("APK passed and fourteen invalid cases rejected.")
