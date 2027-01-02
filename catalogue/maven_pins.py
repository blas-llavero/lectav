# SPDX-License-Identifier: GPL-3.0-or-later
"""Build input continuity only. See 2027-01-02-maven-leman.md and Actions 53203082401."""
import hashlib

REVIEWED = {
    "kotlinx-coroutines-core-jvm-1.8.1.module": "09b81c9d11c2deebf133ad87b707927c1f04099cb611ef008c7725b3eb308329",
    "kotlinx-serialization-core-jvm-1.7.3.module": "73bb4c02793f87c29ef64bea4ba0258076f4d4c963fcda633d1248ef24b4b4ef",
    "kotlinx-coroutines-android-1.8.1.pom": "88e8c7ede4d29b8027a2da6ea9e3ce550c556a4213633f8f6de28bb9fb201c90",
    "kotlinx-coroutines-android-1.8.1.jar": "a134dacf4e6578b29b32e97aa50548d09cb45e3cb3551ce77ac27e55e265d8f5",
    "kotlinx-coroutines-core-jvm-1.8.1.pom": "47c6a50b14151e8faf7f350a95235c37d12abc38bfb055b668974293172daf2c",
    "kotlinx-coroutines-core-jvm-1.8.1.jar": "f3d4f5de1c391bbcc20f3b3435ccbac013521e76b6902d7d59635ec15c1f797e",
    "kotlinx-serialization-core-jvm-1.7.3.pom": "734f5f749208dd0bef3d98caa594cf9222afdf0fee5b6843347a8fe64e240427",
    "kotlinx-serialization-core-jvm-1.7.3.jar": "f0adde45864144475385cf4aa7e0b7feb27f61fcf9472665ed98cc971b06b1eb",
    "kotlinx-coroutines-bom-1.8.1.pom": "563e4aa29fa8fe09a6e1746d0a5b51308f7c7dedc468dc5a0ca810a485877030",
    "kotlinx-serialization-bom-1.7.3.pom": "4226a491c5b59ce909f73b65aa98944191c8dcac3825637c6be1069e6b589a46",
    "kotlinx-coroutines-core-1.8.1.pom": "f88918dbfa8787c4d171ab02553a14ad1def8aa9b0c5c2c20cc99455d3241e22",
    "kotlinx-serialization-core-1.7.3.pom": "31d111776b9af777ca167103f2d61fbeeaa32dae6dd6635906b76d8278ba5730",
    "annotations-23.0.0.pom": "c9490f655132328df2cfbcfdf743f53fc3916d6c1d10437175a6ca6e3a67771c",
    "annotations-23.0.0.jar": "7b0f19724082cbfcbc66e5abea2b9bc92cf08a1ea11e191933ed43801eb3cd05",
    "core-runtime-2.2.0.pom": "0f953706598140d9d8735cdd5aeb1fa35933f4e2f31c0bf3eb81a053a4c8c1a5",
    "core-runtime-2.2.0.aar": "a1be5e0caa2b07623862af6ae21b3ab0718123245184d0e30dea81b53f990a47"
}


def check_maven_input(name, data):
    if hashlib.sha256(data).hexdigest() != REVIEWED.get(name):
        raise ValueError("Unreviewed Maven input: " + name)
