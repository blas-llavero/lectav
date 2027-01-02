"""Run after release-assets.mjs with a real APK. Never edit the original."""
import hashlib
import io
import shutil
import subprocess
import sys
import tempfile
import warnings
from pathlib import Path
from zipfile import ZipFile
from maven_pins import REVIEWED, check_maven_input


def check(path, error=None, cwd=None):
    run = subprocess.run([sys.executable, "catalogue/check-apk.py", path],
                         cwd=cwd, capture_output=True, text=True)
    if error is None:
        run.check_returncode()
    elif not run.returncode or not run.stderr.rstrip().endswith("ValueError: " + error):
        raise AssertionError((error, run.stderr))
    return run.stdout


for key in ("kotlinx-coroutines-core-jvm-1.8.1", "kotlinx-serialization-core-jvm-1.7.3"):
    for extension in ("jar", "pom", "module"):
        if key + "." + extension not in REVIEWED:
            raise AssertionError("Missing build input: " + key + "." + extension)

for name in [*REVIEWED, "unlisted-1.0.jar"]:
    try:
        check_maven_input(name, b"changed")
    except ValueError as exc:
        if str(exc) != "Unreviewed Maven input: " + name:
            raise
    else:
        raise AssertionError(name)
print(len(REVIEWED) + 1, "invalid Maven inputs rejected")

source = Path(sys.argv[1])
check(source)
voice = "assets/lectav-voices.zip"
browser = "META-INF/androidx.browser_browser.version"
androidx_license = "META-INF/androidx/collection/collection-ktx/LICENSE.txt"
arch = "META-INF/androidx.arch.core_core-runtime.version"
with tempfile.TemporaryDirectory() as folder, ZipFile(source) as apk:
    target = Path(folder) / "test.apk"
    # Simulate the same extra file in staging and the APK, then staging drift.
    stage = Path("app/build/reviewedAssets")
    work = Path(folder)
    (work / "catalogue").mkdir()
    for item in ("check-apk.py", "maven_pins.py", "release-pins.json"):
        shutil.copyfile(Path("catalogue") / item, work / "catalogue" / item)
    shutil.copytree(stage, work / stage)
    extra = work / stage / "extra.sqlite"
    messages = "org/bouncycastle/x509/CertPathReviewerMessages.properties"
    for case, reason in [
        ("res/drawable/unreviewed.png", "Unexpected Android resource inventory"),
        ("missing-resource", "Unexpected Android resource inventory"),
        ("modify-xml", "Unexpected Android resource inventory"),
        ("modify-webp", "Unexpected Android resource inventory"),
        ("modify-png", "Unexpected Android resource inventory"),
        ("catalogue.csv", "Unexpected auxiliary APK inventory"),
        ("META-INF/pack.json", "Unexpected auxiliary APK inventory"),
        ("other/classes.dex", "Unexpected auxiliary APK inventory"),
        ("res/raw/pack.xml", "Unexpected Android resource path"),
        ("res/drawable/data.sqlite", "Unexpected Android resource path"),
        ("res/xml/../test.xml", "Unexpected Android resource path"),
        ("extra-native", "Unexpected native library inventory"),
        ("missing-native", "Unexpected native library inventory"),
        ("changed-path", "Changed native dependency"),
        ("changed-store", "Changed native dependency"),
        ("wrong-abi", "Wrong voice JNI architecture"),
        ("missing-kotlin", "Unexpected Kotlin built-ins inventory"),
        ("changed-kotlin", "Unexpected Kotlin built-ins inventory"),
        ("extra-kotlin", "Unexpected Kotlin built-ins inventory"),
        ("missing-handler", "Unexpected coroutine resource inventory"),
        ("changed-probe", "Unexpected coroutine resource inventory"),
        ("changed-core", "Unexpected coroutine resource inventory"),
        ("extra-service", "Unexpected coroutine resource inventory"),
        ("missing-bc", "Unexpected Bouncy Castle resource inventory"),
        ("changed-bc", "Unexpected Bouncy Castle resource inventory"),
        ("extra-bc", "Unexpected Bouncy Castle resource inventory"),
        ("missing-androidx-license", "Unexpected AndroidX license inventory"),
        ("changed-androidx-license", "Incorrect AndroidX license"),
        ("afm", "Missing PDFBox attribution: PDFBox-LICENSE.txt"),
        ("font", "Incorrect PDFBox attribution: OFL.txt"),
        ("missing-marker", "Unexpected AndroidX marker inventory"),
        ("extra-marker", "Unexpected AndroidX marker inventory"),
        ("version", "AndroidX notice mismatch: " + browser),
        ("arch", "Unexpected Arch Core marker"),
        ("extra", "Unexpected runtime asset inventory"),
        ("notice", "Unexpected runtime asset inventory"),
        ("missing-ucd", "Unexpected runtime asset inventory"),
        ("missing-gpl", "Unexpected runtime asset inventory"),
        ("cmn", "Unexpected voice inventory"),
        ("yue", "Unexpected Cantonese dictionary"),
        ("hidden", "Unexpected voice inventory"),
        ("changed", "Unexpected voice inventory"),
        ("th", "Unexpected voice inventory"),
        ("chr", "Unexpected voice inventory"),
        ("duplicate", "Duplicate voice entry"),
    ]:
        with ZipFile(target, "w") as out:
            if "." in case:
                out.writestr(case, b"test")
            if case == "extra-native":
                out.writestr("other/extra.so", b"test")
            for name in apk.namelist():
                if case == "missing-resource" and name == "res/xml/locales_config.xml":
                    continue
                if case == "missing-native" and name == "lib/x86/liblectavvoice.so":
                    continue
                if case == "missing-handler" and name == "META-INF/services/kotlinx.coroutines.CoroutineExceptionHandler":
                    continue
                if case == "missing-kotlin" and name == "kotlin/kotlin.kotlin_builtins":
                    continue
                if case == "missing-bc" and name == messages:
                    continue
                if case == "missing-gpl" and name == "assets/lectav-espeak-license.txt":
                    continue
                if case == "missing-androidx-license" and name == androidx_license:
                    continue
                if case == "missing-ucd" and name == "assets/lectav-ucd-license.txt":
                    continue
                if case == "afm" and name == "assets/licenses/PDFBox-LICENSE.txt":
                    continue
                if case == "missing-marker" and name == browser:
                    continue
                data = apk.read(name)
                if name.startswith("res/") and case == "modify-" + name.rsplit(".", 1)[-1]:
                    data += b"!"
                if ((case == "changed-path" and name == "lib/x86/libandroidx.graphics.path.so")
                        or (case == "changed-store" and name == "lib/arm64-v8a/libdatastore_shared_counter.so")):
                    data += b"!"
                if case == "wrong-abi" and name == "lib/x86/liblectavvoice.so":
                    data = apk.read("lib/armeabi-v7a/liblectavvoice.so")
                if case == "changed-kotlin" and name == "kotlin/reflect/reflect.kotlin_builtins":
                    data += b"!"
                if case == "changed-probe" and name == "DebugProbesKt.bin":
                    data += b"!"
                if case == "changed-core" and name == "META-INF/kotlinx_coroutines_core.version":
                    data = b"1.8.0"
                if case == "changed-bc" and name == messages:
                    data += b"!"
                if case == "changed-androidx-license" and name == androidx_license:
                    data += b"!"
                if case == "font" and name == "assets/licenses/OFL.txt":
                    data = data.replace(b"Liberation Sans", b"")
                if (case == "version" and name == browser) or (case == "arch" and name == arch):
                    data = b"0.0.0\n"
                if name == "assets/lectav-espeak-license.txt" and case == "notice":
                    data += b"!"
                if name == voice and case in {"cmn", "yue", "hidden", "changed", "duplicate", "th", "chr"}:
                    buf = io.BytesIO()
                    with ZipFile(io.BytesIO(data)) as original, ZipFile(buf, "w") as modified:
                        first = next(n for n in original.namelist() if not n.endswith("/"))
                        for n in original.namelist():
                            suffix = b"!" if n == first and case == "changed" else b""
                            entry = original.read(n)
                            if case == "cmn" and n == "espeak-ng-data/cmn_dict":
                                entry += b"synthetic extra list"
                            # Reproduce each mixed inventory from either approved APK.
                            # See 2027-01-01-diccionaris.md. Neither mix is approved.
                            if case in ("th", "chr") and n == "espeak-ng-data/" + case + "_dict":
                                start, end, shift = (1457, 2207, 17) if case == "th" else (1225, 1292, 32)
                                if hashlib.sha256(entry).hexdigest().startswith(("7df6b06b", "67458195")):
                                    shift = end - start - shift
                                cut = start + shift
                                entry = entry[:start] + entry[cut:end] + entry[start:cut] + entry[end:]
                            modified.writestr(n, entry + suffix)
                        if case == "yue":
                            modified.writestr("espeak-ng-data/yue_dict", b"synthetic test")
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
            if case == "extra-service":
                out.writestr("META-INF/services/kotlinx.coroutines.Test", b"test")
            if case == "extra-kotlin":
                out.writestr("extra.kotlin_builtins", b"test")
            if case == "extra-bc":
                out.writestr("org/bouncycastle/extra.properties", b"test")
            if case == "extra-marker":
                out.writestr("META-INF/androidx.unreviewed_test.version", b"1.0.0\n")
        output = check(target, reason)
        if case in ("th", "chr"):
            mixed = ("7e0f09f4b67d577e6e524288d1fe56c466f0f2a4f3f8aeec26228011644d38a5",
                     "072744cb29ca6e686c6902f8dbb47eba9d2af98b3698adc0ba8cf08e2e21382c")
            if not any("Voice inventory SHA256 " + digest in output for digest in mixed):
                raise AssertionError("Unexpected mixed voice fixture")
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
print("APK passed and forty-eight invalid cases rejected.")
