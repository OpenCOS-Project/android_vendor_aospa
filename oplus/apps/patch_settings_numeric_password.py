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

OLD = """    const/4 v10, 0x4

    const/4 v11, 0x4

    const/4 v12, 0x1

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    invoke-direct/range {v9 .. v19}, Landroid/app/admin/PasswordMetrics;-><init>(IIIIIIIIII)V
"""

NEW = OLD.replace("const/4 v12, 0x1", "const/4 v12, 0x0", 1)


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
    target = work / "smali/com/oplus/settings/feature/password/ChooseLockPasswordFragment.smali"
    text = target.read_text()
    assert text.count(OLD) == 1
    assert NEW not in text
    text = text.replace(OLD, NEW, 1)
    target.write_text(text)
    out = work / "classes2-patched.dex"
    subprocess.run(["smali", "assemble", "-a", "37", "-j", "1", str(work / "smali"), "-o", str(out)],
                   check=True)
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
