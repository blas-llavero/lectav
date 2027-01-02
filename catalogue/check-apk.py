"""Compare every packaged catalogue asset with its reviewed build input."""
import io
import re
import os
import hashlib
import urllib.request
import xml.etree.ElementTree as ET
import subprocess
import json
from pathlib import Path
from sys import argv
from zipfile import ZipFile
from maven_pins import check_maven_input

# SHA-256 over sorted UTF-8 paths, space, uncompressed SHA-256 hex and LF.
# See docs/catalogue-proposals/2026-12-31-0423-inventari-apk.md.
RUNTIME = "3661022c35721fb4b1cac2d3a6dc79c6c44e28967026ed7659a3db0faa9263d5"
VOICE_SETS = {
    "dff0f50b98c4a2de926e420db64a783f0b7116c59b452c72c50fceb29150ef99",
    "fd3efdc3906ee05720ed2318775715d913ec36a611e96416e5d6560b4dbd8998",
}


def inventory(archive, paths):
    digest = hashlib.sha256()
    for path in sorted(paths):
        if "\n" in path or archive.getinfo(path).orig_filename != path:
            raise ValueError("Invalid asset path")
        checksum = hashlib.sha256(archive.read(path)).hexdigest()
        digest.update(f"{path} {checksum}\n".encode())
    return digest.hexdigest()


def check_native(apk):
    # Continuity with 0.9.94 and 0.9.95, not a grant of rights.
    machines = {"arm64-v8a": (2, 183), "armeabi-v7a": (1, 40),
                "x86": (1, 3), "x86_64": (2, 62)}
    dependencies = {f"lib/{abi}/lib{name}.so" for abi in machines
                    for name in ("androidx.graphics.path", "datastore_shared_counter")}
    voices = {f"lib/{abi}/liblectavvoice.so" for abi in machines}
    paths = [n for n in apk.namelist() if n.lower().startswith("lib/") or n.lower().endswith(".so")]
    if len(paths) != len(set(paths)) or set(paths) != dependencies | voices:
        raise ValueError("Unexpected native library inventory")
    if inventory(apk, dependencies) != "51ccb1692c995622c018da7e33524024dd119288fad5e8cdc24d4781ee0ceb1e":
        raise ValueError("Changed native dependency")
    # Voice JNI is built from source and may change between builds.
    for abi, (bits, machine) in machines.items():
        with apk.open(f"lib/{abi}/liblectavvoice.so") as lib:
            header = lib.read(20)
        if (header[:7] != b"\x7fELF" + bytes([bits, 1, 1])
                or header[16:20] != bytes([3, 0, machine, 0])):
            raise ValueError("Wrong voice JNI architecture")


def check_androidx_licenses(apk, runtime, apache):
    # These notices live outside assets/. Match paths, versions and exact text.
    modules = {
        "annotation/annotation": "1.9.1",
        "collection/collection": "1.5.0",
        "collection/collection-ktx": "1.5.0",
        "lifecycle/lifecycle-common": "2.9.0",
        "lifecycle/lifecycle-common-java8": "2.9.0",
    }
    names = [n for n in apk.namelist()
             if n.startswith("META-INF/androidx/") and n.endswith("/LICENSE.txt")]
    if sorted(names) != sorted(f"META-INF/androidx/{m}/LICENSE.txt" for m in modules):
        raise ValueError("Unexpected AndroidX license inventory")
    lines = runtime.read_text(encoding="utf-8").splitlines()
    reference = apache.read_bytes()
    for module, version in modules.items():
        coordinate = "androidx." + module.replace("/", ":") + ":" + version
        if lines.count(coordinate + " Apache-2.0") != 1:
            raise ValueError("Missing AndroidX license coordinate")
        if apk.read(f"META-INF/androidx/{module}/LICENSE.txt") != reference:
            raise ValueError("Incorrect AndroidX license")


def check_androidx(apk, notices):
    # 0.9.91 marker paths, sorted UTF-8 with one LF per path.
    markers = sorted(n for n in apk.namelist()
                     if n.startswith("META-INF/androidx.") and n.endswith(".version"))
    paths = "".join(n + "\n" for n in markers).encode()
    if hashlib.sha256(paths).hexdigest() != "3111107847383b39d076cf0fab5532d89f52dd516969904f2ee7fc75ef86028d":
        raise ValueError("Unexpected AndroidX marker inventory")
    versions = {}
    for line in notices.read_text(encoding="utf-8").splitlines():
        group, module, version = line.split()[0].split(":")
        if group.startswith("androidx."):
            path = f"META-INF/{group}_{module}.version"
            if path in versions:
                raise ValueError("Ambiguous AndroidX coordinates")
            versions[path] = version
    for path in markers:
        version = versions.get(path)
        data = apk.read(path)
        if path == "META-INF/androidx.arch.core_core-runtime.version":
            # Non-numeric upstream marker. Keep the separate AAR/POM checks in CI.
            if version != "2.2.0" or hashlib.sha256(data).hexdigest() != "1b7c606370188534dac5561fba2b2988093829697fce9e6e8832e9291d24ed00":
                raise ValueError("Unexpected Arch Core marker")
        elif not version or data != (version + "\n").encode():
            raise ValueError("AndroidX notice mismatch: " + path)


root = Path("app/build/reviewedAssets")
with ZipFile(argv[1]) as apk:
    probe_digest = None
    if os.environ.get("GITHUB_ACTIONS") == "true":
        cache = Path(os.environ.get("GRADLE_USER_HOME", Path.home() / ".gradle"))
        for module, version in (("kotlinx-coroutines-android", "1.8.1"),
                                ("kotlinx-coroutines-core-jvm", "1.8.1"),
                                ("kotlinx-serialization-core-jvm", "1.7.3"),
                                ("kotlinx-coroutines-bom", "1.8.1"),
                                ("kotlinx-serialization-bom", "1.7.3"),
                                ("kotlinx-coroutines-core", "1.8.1"),
                                ("kotlinx-serialization-core", "1.7.3"),
                                ("annotations", "23.0.0")):
            group = "org.jetbrains" if module == "annotations" else "org.jetbrains.kotlinx"
            base = "https://repo.maven.apache.org/maven2/" + group.replace(".", "/") + "/"
            folder = cache / "caches/modules-2/files-2.1" / group / module / version
            metadata_only = module.endswith(("-bom", "-core"))
            # Gradle's content-store directory can omit leading zeroes in SHA-1.
            # Compare the resolved bytes with the original Maven Central artifact too.
            def verify_maven_file(path):
                data = path.read_bytes()
                if int(hashlib.sha1(data).hexdigest(), 16) != int(path.parent.name, 16):
                    raise ValueError("Cache checksum mismatch for " + module)
                uri = (base +
                       f"{module}/{version}/{path.name}")
                with urllib.request.urlopen(uri, timeout=30) as response:
                    if response.read(len(data)+1) != data:
                        raise ValueError("Maven Central byte mismatch for " + module)
            if not metadata_only:
                jar, = folder.glob(f"*/{module}-{version}.jar")
                verify_maven_file(jar)
                check_maven_input(jar.name, jar.read_bytes())
                if module == "kotlinx-coroutines-core-jvm":
                    with ZipFile(jar) as core_jar:
                        if core_jar.namelist().count("DebugProbesKt.bin") != 1:
                            raise ValueError("Missing or duplicate coroutine probe in Maven JAR")
                        probe_digest = hashlib.sha256(core_jar.read("DebugProbesKt.bin")).hexdigest()
            descriptors = list(folder.glob(f"*/{module}-{version}.module"))
            metadata = []
            for descriptor in descriptors:
                verify_maven_file(descriptor)
                metadata.append(descriptor.read_bytes())
            if not descriptors and module.endswith("-core-jvm"):
                uri = (base +
                       f"{module}/{version}/{module}-{version}.module")
                with urllib.request.urlopen(uri, timeout=30) as response:
                    metadata.append(response.read(1048576))
            for data in metadata:
                if module.endswith("-core-jvm"):
                    check_maven_input(f"{module}-{version}.module", data)
                model = json.loads(data)
                component = model["component"]
                if module.endswith("-core-jvm"):
                    hashes = {file.get("sha256") for variant in model["variants"]
                              for file in variant.get("files", []) if file["url"] == jar.name}
                    if hashes != {hashlib.sha256(jar.read_bytes()).hexdigest()}:
                        raise ValueError("Gradle JAR digest mismatch for " + module)
                if (component["group"] != group or component["version"] != version
                        or component["module"] not in (module, module.removesuffix("-jvm"))):
                    raise ValueError("Unexpected Gradle coordinates for " + module)
                print(module, version, "metadata SHA256", hashlib.sha256(data).hexdigest())
            poms = list(folder.glob(f"*/{module}-{version}.pom"))
            if poms:
                pom, = poms
                xml = pom.read_bytes()
                verify_maven_file(pom)
            else:
                uri = (base +
                       f"{module}/{version}/{module}-{version}.pom")
                with urllib.request.urlopen(uri, timeout=30) as response:
                    xml = response.read(262144)
            check_maven_input(f"{module}-{version}.pom", xml)
            meta = ET.fromstring(xml)
            if [meta.findtext("{*}" + k) for k in ("groupId", "artifactId", "version")] != [
                    group, module, version]:
                raise ValueError("Unexpected coordinates for " + module)
            licenses = meta.findall("./{*}licenses/{*}license/{*}url")
            if len(licenses) != 1 or (licenses[0].text or "").strip() not in {
                    f"{scheme}://www.apache.org/licenses/LICENSE-2.0{suffix}"
                    for scheme in ("http", "https") for suffix in ("", ".txt")}:
                raise ValueError("Expected Apache 2.0 for " + module)
            if metadata_only:
                print(module, version, "POM SHA256", hashlib.sha256(xml).hexdigest())
                continue
            print(module, version, "POM SHA256", hashlib.sha256(xml).hexdigest(),
                  "JAR SHA256", hashlib.sha256(jar.read_bytes()).hexdigest())
        core = cache / "caches/modules-2/files-2.1/androidx.arch.core/core-runtime/2.2.0"
        aar, = core.glob("*/core-runtime-2.2.0.aar")
        # Gradle can resolve solely via .module metadata and leave the POM uncached.
        poms = list(core.glob("*/core-runtime-2.2.0.pom"))
        for artifact in (aar, *poms):
            if hashlib.sha1(artifact.read_bytes()).hexdigest() != artifact.parent.name:
                raise ValueError("Gradle cache checksum mismatch for " + artifact.name)
        if poms:
            pom, = poms
            xml = pom.read_bytes()
        else:
            url = ("https://dl.google.com/dl/android/maven2/androidx/arch/core/"
                   "core-runtime/2.2.0/core-runtime-2.2.0.pom")
            with urllib.request.urlopen(url, timeout=30) as response:
                xml = response.read(262144)
        check_maven_input(aar.name, aar.read_bytes())
        check_maven_input("core-runtime-2.2.0.pom", xml)
        print("core-runtime POM SHA256", hashlib.sha256(xml).hexdigest())
        metadata = ET.fromstring(xml)
        if [metadata.findtext("{*}" + k) for k in ("groupId", "artifactId", "version")] != [
                "androidx.arch.core", "core-runtime", "2.2.0"]:
            raise ValueError("Unexpected core-runtime coordinates")
        if not any("apache.org/licenses/LICENSE-2.0" in (url.text or "")
                   for url in metadata.findall("./{*}licenses/{*}license/{*}url")):
            raise ValueError("Missing core-runtime Apache 2.0 license")
        marker = "META-INF/androidx.arch.core_core-runtime.version"
        with ZipFile(aar) as source, ZipFile(io.BytesIO(source.read("classes.jar"))) as classes:
            if classes.read(marker) != apk.read(marker):
                raise ValueError("AndroidX core-runtime marker mismatch")
        print("core-runtime 2.2.0 AAR SHA256", hashlib.sha256(aar.read_bytes()).hexdigest())
    # Recheck the staging tree independently. APK and staging can drift together.
    prefix = "app/src/main/assets/"
    pins = json.loads(Path("catalogue/release-pins.json").read_text(encoding="utf-8"))
    pinned = {"assets/" + key[len(prefix):]: value for key, value in pins.items()
              if key.startswith(prefix)}
    expected = {}
    if root.is_symlink() or not root.is_dir():
        raise ValueError("Invalid reviewed asset root")
    for path in root.rglob("*"):
        if path.is_symlink() or not (path.is_dir() or path.is_file()):
            raise ValueError("Invalid reviewed asset type")
        if path.is_file():
            expected["assets/" + path.relative_to(root).as_posix()] = path
    if expected.keys() != set(pinned) | {"assets/territories.json", "assets/catalogue-notices.txt"}:
        raise ValueError("Unexpected reviewed asset inventory")
    for name, checksum in pinned.items():
        if hashlib.sha256(expected[name].read_bytes()).hexdigest() != checksum:
            raise ValueError("Reviewed asset checksum mismatch")
    if not {"assets/territories.json", "assets/catalogue-notices.txt"} <= expected.keys():
        raise ValueError("Missing catalogue or attribution")
    # Dependency resources outside assets/. A match only establishes continuity.
    check_native(apk)
    coroutines = [n for n in apk.namelist() if n.startswith(
        ("META-INF/kotlinx", "META-INF/services/kotlinx", "DebugProbesKt"))]
    if len(coroutines) != 5 or len(set(coroutines)) != 5 or inventory(apk, coroutines) != (
            "5de57c001ece245e209242da13484bb6c5f8873d2d0a01af038ee8cf0afebb66"):
        raise ValueError("Unexpected coroutine resource inventory")
    notices = expected["assets/licenses/Runtime.txt"].read_text(encoding="utf-8").splitlines()
    for marker, module in (("android", "android"), ("core", "core-jvm")):
        version = apk.read("META-INF/kotlinx_coroutines_" + marker + ".version").decode("ascii")
        if notices.count(f"org.jetbrains.kotlinx:kotlinx-coroutines-{module}:{version} Apache-2.0") != 1:
            raise ValueError("Coroutine attribution mismatch")
    if os.environ.get("GITHUB_ACTIONS") == "true":
        if probe_digest != hashlib.sha256(apk.read("DebugProbesKt.bin")).hexdigest():
            raise ValueError("Coroutine probe differs from Maven JAR")
        print("Verified coroutine probe SHA256", probe_digest)
    builtins = [n for n in apk.namelist() if n.startswith("kotlin/") or n.endswith(".kotlin_builtins")]
    if len(builtins) != 8 or len(set(builtins)) != 8 or inventory(apk, builtins) != (
            "4091af58ab11c8303c44187ed478ef11015a2223545ad90216210adf269f9f9c"):
        raise ValueError("Unexpected Kotlin built-ins inventory")
    if notices.count("org.jetbrains.kotlin:kotlin-stdlib:2.3.21 Apache-2.0") != 1:
        raise ValueError("Kotlin stdlib attribution mismatch")
    bc = [n for n in apk.namelist() if n.startswith("org/bouncycastle/")]
    if len(bc) != 7 or len(set(bc)) != 7 or inventory(apk, bc) != (
            "635fee383d3ff0dbaf300b05eb3cfa49d19b173c6743369ac084863aeb63215a"):
        raise ValueError("Unexpected Bouncy Castle resource inventory")
    check_androidx_licenses(apk, expected["assets/licenses/Runtime.txt"], expected["assets/licenses/Apache-2.0.txt"])
    check_androidx(apk, expected["assets/licenses/Runtime.txt"])
    approved = json.loads(subprocess.check_output(["node", "catalogue/check-data-rights.mjs", "--export"]))
    if json.loads(apk.read("assets/territories.json")) != approved["territories"]:
        raise ValueError("Missing or unexpected course")
    if apk.read("assets/catalogue-notices.txt").decode() != approved["notices"]:
        raise ValueError("Incorrect catalogue attribution")
    voice_zip = "assets/lectav-voices.zip"
    runtime = {n for n in apk.namelist() if n.startswith("assets/")} - expected.keys() - {voice_zip}
    # Runtime assets come from dependencies, outside the staged input tree.
    for file, markers in {
        "PDFBox-LICENSE.txt": (b"Adobe Font Metrics (AFM)", b"CMaps for PDF Fonts"),
        "PDFBox-NOTICE.txt": (b"Apache PDFBox",),
        "OFL.txt": (b"Liberation Sans", b"SIL OPEN FONT LICENSE Version 1.1"),
        "Runtime.txt": (b"com.tom-roush:pdfbox-android:2.0.27.0 Apache-2.0",),
    }.items():
        path = "assets/licenses/" + file
        if path not in apk.namelist() or path not in expected:
            raise ValueError("Missing PDFBox attribution: " + file)
        notice = apk.read(path)
        if notice != expected[path].read_bytes() or not all(m in notice for m in markers):
            raise ValueError("Incorrect PDFBox attribution: " + file)
    if inventory(apk, runtime) != RUNTIME:
        raise ValueError("Unexpected runtime asset inventory")
    with ZipFile(io.BytesIO(apk.read(voice_zip))) as voices:
        if any(n.endswith("/yue_dict") for n in voices.namelist()):
            raise ValueError("Unexpected Cantonese dictionary")
        if len(set(voices.namelist())) != len(voices.namelist()):
            raise ValueError("Duplicate voice entry")
        voice_digest = inventory(voices, voices.namelist())
        # Report only fixed paths and hashes, never unexpected archive contents.
        print("Voice inventory SHA256", voice_digest)
        for language in ("th", "chr"):
            path = "espeak-ng-data/" + language + "_dict"
            if path in voices.namelist():
                print(language, "dictionary SHA256", hashlib.sha256(voices.read(path)).hexdigest())
        if voice_digest not in VOICE_SETS:
            raise ValueError("Unexpected voice inventory")
    for notice in ("licenses/Runtime.txt", "licenses/LECTAV-GPL-3.0.txt", "licenses/Apache-2.0.txt", "licenses/BouncyCastle.txt",
                   "lectav-ucd-license.txt", "licenses/PDFBox-LICENSE.txt", "licenses/PDFBox-NOTICE.txt",
                   "licenses/OFL.txt", "licenses/Markdown-dependencies.txt"):
        if not apk.read("assets/"+notice).strip():
            raise ValueError(notice)
    names = apk.namelist()
    dex = [apk.read(n) for n in names if n.endswith(".dex")]
    for endpoint in (b"https://auth.openai.com/api/accounts/authorize",
                     b"https://api.openai.com/v1/models", b"https://api.openai.com/v1/responses"):
        if not any(endpoint in code for code in dex):
            raise ValueError("Missing optional ChatGPT integration")
    del dex
    if len(set(names)) != len(names):
        raise ValueError("Duplicate APK entry")
    for name in names:
        if name.startswith("assets/") and name not in expected:
            # AndroidX and other runtime libraries can supply non-catalogue assets.
            if name.startswith(("assets/packs/", "assets/geo/", "assets/math/", "assets/licenses/")) or name.lower().endswith((".json", ".tsv", ".csv")):
                raise ValueError(name)
        if name.lower().endswith((".onnx", ".tar.bz2")): raise ValueError(name)
        if name.endswith(".dex"):
            code = apk.read(name)
            for marker in (b"Lcom/google/firebase/", b"Lcom/google/android/gms/ads/",
                           b"vits-piper-", b"lectav_pack_files", b"lectav_country_packs", b"lectav_regional_catalogues",
                           b"catalogue-ES-CT-", b"raw.githubusercontent.com/blas-llavero/lectav/main/catalogue"):
                if marker in code:
                    raise ValueError(marker)
    for name, path in expected.items():
        if apk.read(name) != path.read_bytes():
            raise ValueError(name)
    # Close gaps outside assets and the component-specific checks above.
    # Only ordinary generated app files are exempt from the auxiliary digest.
    auxiliary = []
    resources = []
    for name in names:
        if name.startswith(("assets/", "lib/")) or name in ("AndroidManifest.xml", "resources.arsc"):
            continue
        if re.fullmatch(r"classes(?:[2-9]|[1-9][0-9]+)?\.dex", name):
            continue
        if name.startswith("res/"):
            if not re.fullmatch(
                    r"res/(?:anim|animator|color|drawable|interpolator|layout|mipmap|xml)"
                    r"(?:-[A-Za-z0-9+]+)*/[A-Za-z0-9_]+(?:\.9)?\.(?:xml|png|webp)", name):
                raise ValueError("Unexpected Android resource path")
            resources.append(name)
            continue
        auxiliary.append(name)
    # Byte continuity with 0.9.94 and 0.9.95. Review resource changes before updating.
    if inventory(apk, resources) != "0b76428333fd25e9a2e4228ab58c67542fc0c0c0a6f7c71f9d5104f335c7c040":
        raise ValueError("Unexpected Android resource inventory")
    if inventory(apk, auxiliary) != "19fa6bbdfe86c1cd42cef5ca8c7fb46e6bf6616663e8ac3c7581d320c48690ed":
        raise ValueError("Unexpected auxiliary APK inventory")
    print("Verified", len(expected), "assets. No historical packs or cache keys.")
