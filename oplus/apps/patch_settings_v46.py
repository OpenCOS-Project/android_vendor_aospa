import os
import pathlib
import re
import subprocess
import sys
import tempfile
import zipfile

MEDIA_EXTENSIONS = {
    ".aac", ".amr", ".avi", ".awb", ".flac", ".imy", ".m2ts", ".m4a",
    ".mid", ".midi", ".mkv", ".mov", ".mp3", ".mp4", ".mpeg", ".mpg",
    ".mxmf", ".ogg", ".opus", ".rtttl", ".ts", ".wav", ".webm", ".wma",
    ".wmv", ".xmf", ".3gp",
}

EDITS = {
    "com/oplus/settings/feature/password/ChooseLockPasswordFragment.smali": [
        ("    if-eqz p1, :cond_36\n", "    goto :cond_36\n"),
        ("    move-result v1\n\n    iput-boolean v1, v0, Lcom/oplus/settings/feature/password/ChooseLockPasswordFragment;->mIsSimplePin:Z\n",
         "    move-result v1\n\n    const/4 v1, 0x0\n\n    iput-boolean v1, v0, Lcom/oplus/settings/feature/password/ChooseLockPasswordFragment;->mIsSimplePin:Z\n"),
    ],
    "com/oplus/settings/feature/deviceinfo/controller/OplusFirmwareVersionPreferenceController.smali": [
        ("    if-eqz v0, :cond_47\n", "    goto :goto_81\n"),
    ],
}


def stored_entry(name):
    lower = name.lower()
    return (lower == "resources.arsc" or lower.endswith(".so")
            or re.match(r"res/raw[^/]*/", lower) is not None
            or os.path.splitext(lower)[1] in MEDIA_EXTENSIONS)


def patched_classes_dex(data, work):
    dex = work / "classes2.dex"
    dex.write_bytes(data)
    subprocess.run(["baksmali", "disassemble", str(dex), "-o", str(work / "smali")],
                   check=True)
    for relative, edits in EDITS.items():
        target = work / "smali" / relative
        text = target.read_text()
        for old, new in edits:
            assert text.count(old) == 1, (relative, old)
            text = text.replace(old, new, 1)
        target.write_text(text)
    out = work / "classes2-patched.dex"
    subprocess.run(["smali", "assemble", "-a", "37", "-j", "1", str(work / "smali"),
                    "-o", str(out)], check=True)
    return out.read_bytes()


def main(source, destination):
    with tempfile.TemporaryDirectory() as tmp:
        work = pathlib.Path(tmp)
        with zipfile.ZipFile(source) as donor, zipfile.ZipFile(destination, "w") as output:
            for entry in donor.infolist():
                data = donor.read(entry)
                if entry.filename == "classes2.dex":
                    data = patched_classes_dex(data, work)
                info = zipfile.ZipInfo(entry.filename, date_time=entry.date_time)
                info.compress_type = (zipfile.ZIP_STORED if stored_entry(entry.filename)
                                      else zipfile.ZIP_DEFLATED)
                info.external_attr = entry.external_attr
                output.writestr(info, data)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
