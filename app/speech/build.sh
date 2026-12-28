#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
set -euo pipefail
cd "$(dirname "$0")/../.."
work="$PWD/app/build/speech"
out="$PWD/app/build/builtinSpeech"
src="$work/source"
mkdir -p "$work" "$out/assets" "$out/libs"
rev=c4870adfa25b1a32b4361592f1be8a40337c58d6c
if ! test -f "$src/$rev"; then
  rm -rf "$src"
  git clone --quiet --depth 1 --branch 1.52.0 https://github.com/espeak-ng/espeak-ng.git "$src"
  test "$(git -C "$src" rev-parse HEAD)" = "$rev"
  touch "$src/$rev"
fi
# Synchronous PCM needs no audio drivers, external voices or time stretching.
# Disable third-party discovery, including the automatic Sonic fetch.
printf 'set(HAVE_PTHREAD OFF)\n' > "$src/cmake/deps.cmake"
cp app/speech/voice.c "$src/voice.c"
sed -i '/^# LECTAV bridge/,$d' "$src/CMakeLists.txt"
cat >> "$src/CMakeLists.txt" <<'END'

# LECTAV bridge
if(ANDROID)
  add_library(lectavvoice SHARED voice.c)
  target_link_libraries(lectavvoice PRIVATE espeak-ng)
  target_link_options(lectavvoice PRIVATE "-Wl,-z,max-page-size=16384" "-Wl,--exclude-libs,ALL")
endif()
END
opts=(-DCMAKE_BUILD_TYPE=Release -DCMAKE_POSITION_INDEPENDENT_CODE=ON -DUSE_SPEECHPLAYER=OFF -DBUILD_SHARED_LIBS=OFF)
cmake -S "$src" -B "$work/host" "${opts[@]}"
cmake --build "$work/host" --target data -j4 > "$work/data.log" 2>&1 || { tail -60 "$work/data.log"; exit 1; }
cd "$work/host"
for lang in en ca es fr pt de ar hi cmn ja it; do
  for variant in f3 m3; do
    ESPEAK_DATA_PATH=$PWD src/espeak-ng -v "$lang+$variant" -w sample.wav "123"
    test "$(stat -c%s sample.wav)" -gt 1000
  done
  echo "PCM verified $lang"
done
rm -f "$out/assets/lectav-voices.zip"
zip -qr "$out/assets/lectav-voices.zip" espeak-ng-data
cp "$src/COPYING" "$out/assets/lectav-espeak-license.txt"
cd - >/dev/null
ndk="${ANDROID_NDK_HOME:-$ANDROID_HOME/ndk/27.2.12479018}"
for abi in arm64-v8a armeabi-v7a x86_64 x86; do
  cmake -S "$src" -B "$work/$abi" "${opts[@]}" -DCMAKE_TOOLCHAIN_FILE="$ndk/build/cmake/android.toolchain.cmake" -DANDROID_ABI="$abi" -DANDROID_PLATFORM=android-26
  cmake --build "$work/$abi" --target lectavvoice -j4 > "$work/$abi.log" 2>&1 || { tail -60 "$work/$abi.log"; exit 1; }
  mkdir -p "$out/libs/$abi"
  cp "$work/$abi/liblectavvoice.so" "$out/libs/$abi/"
done
