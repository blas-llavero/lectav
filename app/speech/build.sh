#!/usr/bin/env bash
# SPDX-License-Identifier: GPL-3.0-or-later
set -euo pipefail
cd "$(dirname "$0")/../.."
work="$PWD/app/build/speech"
out="$PWD/app/build/builtinSpeech"
src="$work/source"
mkdir -p "$work" "$out/assets" "$out/libs"
rev=4870adfa25b1a32b4361592f1be8a40337c58d6c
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
opts=(-DEXTRA_cmn=OFF -DEXTRA_yue=OFF -DCMAKE_BUILD_TYPE=Release -DCMAKE_POSITION_INDEPENDENT_CODE=ON -DUSE_SPEECHPLAYER=OFF -DBUILD_SHARED_LIBS=OFF)
cmake -S "$src" -B "$work/host" "${opts[@]}"
cmake --build "$work/host" --target data -j4 > "$work/data.log" 2>&1 || { tail -60 "$work/data.log"; exit 1; }
cd "$work/host"
# Exclude both untraced extra word lists, also after incremental builds.
rm -f espeak-ng-data/yue_dict
grep -qx 'EXTRA_cmn:BOOL=OFF' CMakeCache.txt
grep -qx 'EXTRA_yue:BOOL=OFF' CMakeCache.txt
cp "$src/src/ucd-tools/COPYING.UCD" "$out/assets/lectav-ucd-license.txt"
for lang in en ca es fr pt de ar hi cmn ja it nl pl ru tr ro sv el uk ko; do
  for variant in f3 m3; do
    ESPEAK_DATA_PATH=$PWD src/espeak-ng -v "$lang+$variant" -w sample.wav "123"
    test "$(stat -c%s sample.wav)" -gt 1000
  done
  echo "PCM verified $lang"
done
# Exercise the exact JNI bridge, not just the command-line synthesizer.
cc -shared -fPIC -I"$JAVA_HOME/include" -I"$JAVA_HOME/include/linux" -I"$src/src/include" "$src/voice.c" src/libespeak-ng/libespeak-ng.a src/ucd-tools/libucd.a -lm -o liblectavvoice.so
cat > BuiltinSpeech.java <<'JAVA'
package com.blasllavero.lectav;
public class BuiltinSpeech {
  native byte[] render(String root, String voice, byte[] text);
  public static void main(String[] args) {
    System.loadLibrary("lectavvoice");
    BuiltinSpeech engine = new BuiltinSpeech();
    String[] examples = {"Hello class", "Bon dia, com estàs?", "Hola clase", "Bonjour", "Bom dia", "Guten Tag", "مَرْحَبًا", "नमस्ते", "你好", "こんにちは", "Buongiorno", "Goedemorgen", "Dzień dobry", "Добрый день", "Merhaba", "Bună ziua", "God morgon", "Καλημέρα", "Добрий день", "안녕하세요"};
    if(args.length!=examples.length) throw new AssertionError();
    for(int i=0;i<args.length;i++) {
      String lang=args[i];
      byte[] previous=null;
      for(String voice : new String[]{"+f3","+m3"}) {
      byte[] pcm = engine.render(System.getProperty("user.dir"),lang+voice,(examples[i]+(char)0).getBytes(java.nio.charset.StandardCharsets.UTF_8));
      if(pcm==null || pcm.length<1000 || pcm.length%2!=0) throw new AssertionError(lang+voice);
      int peak=0;
      for(int k=0;k<pcm.length;k+=2) peak=Math.max(peak,Math.abs((pcm[k]&255)+(pcm[k+1]<<8)));
      if(peak<100 || java.util.Arrays.equals(previous,pcm)) throw new AssertionError(lang+voice);
      previous=pcm;
      System.out.println("JNI audio OK: "+lang+voice+" "+pcm.length);
      }
    }
  }
}
JAVA
javac -encoding UTF-8 -d . BuiltinSpeech.java
java -Djava.library.path=. com.blasllavero.lectav.BuiltinSpeech en ca es fr pt de ar hi cmn ja it nl pl ru tr ro sv el uk ko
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
