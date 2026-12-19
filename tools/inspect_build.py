#!/usr/bin/env python3
"""Verify and inventory the supplied Project C.A.R.L. Windows Unity build.

This tool does not modify the archive or claim to convert a Windows player to APK.
"""
from __future__ import annotations
import argparse
import hashlib
import json
import os
import struct
import zipfile
from collections import Counter

EXPECTED = {
    "CARL.exe",
    "UnityPlayer.dll",
    "GameAssembly.dll",
    "CARL_Data/il2cpp_data/Metadata/global-metadata.dat",
    "CARL_Data/ScriptingAssemblies.json",
    "CARL_Data/app.info",
}

def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("archive", help="Path to carl-windows-demo.zip")
    args = ap.parse_args()
    digest = hashlib.sha256()
    with open(args.archive, "rb") as f:
        for block in iter(lambda: f.read(1024 * 1024), b""):
            digest.update(block)
    with zipfile.ZipFile(args.archive) as z:
        names = set(z.namelist())
        missing = sorted(EXPECTED - names)
        entries = [x for x in z.infolist() if not x.is_dir()]
        metadata = z.read("CARL_Data/il2cpp_data/Metadata/global-metadata.dat")
        magic, version = struct.unpack_from("<II", metadata)
        app_info = z.read("CARL_Data/app.info").decode("utf-8", "replace").strip()
        assemblies = json.loads(z.read("CARL_Data/ScriptingAssemblies.json"))
    result = {
        "archive_sha256": digest.hexdigest(),
        "file_count": len(entries),
        "uncompressed_bytes": sum(x.file_size for x in entries),
        "missing_expected_files": missing,
        "app_info": app_info,
        "il2cpp_metadata_magic": hex(magic),
        "il2cpp_metadata_version": version,
        "scripting_assemblies": assemblies.get("names", []),
        "windows_player_files_present": all(x in names for x in
            ("CARL.exe", "UnityPlayer.dll", "GameAssembly.dll")),
        "android_project_markers_present": {
            "Assets_directory": any(x.startswith("Assets/") for x in names),
            "Packages_manifest": "Packages/manifest.json" in names,
            "ProjectSettings_directory": any(x.startswith("ProjectSettings/") for x in names),
            "Gradle_or_apk": any(x.endswith((".gradle", ".apk")) for x in names),
        },
        "largest_files": [
            {"path": x.filename, "bytes": x.file_size}
            for x in sorted(entries, key=lambda x: x.file_size, reverse=True)[:12]
        ],
        "conclusion": (
            "Windows Unity IL2CPP player archive; not a buildable Unity Editor project "
            "and not an Android APK input by itself."
        ),
    }
    print(json.dumps(result, indent=2))
    return 1 if missing else 0

if __name__ == "__main__":
    raise SystemExit(main())
