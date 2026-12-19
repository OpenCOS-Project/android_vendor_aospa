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

OLD_ADD = """    invoke-direct {p0, p1, p2}, Lcom/android/launcher3/util/FlagOp;->lambda$addFlag$1(II)I

    move-result p0

    return p0
"""

NEW_ADD = """    invoke-interface {p0, p2}, Lcom/android/launcher3/util/FlagOp;->apply(I)I

    move-result p0

    or-int/2addr p0, p1

    return p0
"""

OLD_REMOVE = """    invoke-direct {p0, p1, p2}, Lcom/android/launcher3/util/FlagOp;->lambda$removeFlag$2(II)I

    move-result p0

    return p0
"""

NEW_REMOVE = """    invoke-interface {p0, p2}, Lcom/android/launcher3/util/FlagOp;->apply(I)I

    move-result p0

    not-int p1, p1

    and-int/2addr p0, p1

    return p0
"""


def stored_entry(name):
    lower = name.lower()
    return (lower == "resources.arsc" or lower.endswith(".so")
            or re.match(r"res/raw[^/]*/", lower) is not None
            or os.path.splitext(lower)[1] in MEDIA_EXTENSIONS)


def patched_classes_dex(data, work):
    dex = work / "classes.dex"
    dex.write_bytes(data)
    subprocess.run(["baksmali", "disassemble", str(dex), "-o", str(work / "smali")],
                   check=True)
    target = work / "smali/com/android/launcher3/util/FlagOp.smali"
    text = target.read_text()
    assert text.count(OLD_ADD) == 1
    assert text.count(OLD_REMOVE) == 1
    text = text.replace(OLD_ADD, NEW_ADD, 1)
    text = text.replace(OLD_REMOVE, NEW_REMOVE, 1)
    assert "invoke-direct {p0, p1, p2}, Lcom/android/launcher3/util/FlagOp;" not in text
    target.write_text(text)
    out = work / "classes-patched.dex"
    subprocess.run(["smali", "assemble", "-a", "37", "-j", "1",
                    str(work / "smali"), "-o", str(out)],
                   check=True)
    return out.read_bytes()


def main(source, destination):
    with tempfile.TemporaryDirectory() as tmp:
        work = pathlib.Path(tmp)
        with zipfile.ZipFile(source) as donor, zipfile.ZipFile(destination, "w") as output:
            for entry in donor.infolist():
                data = donor.read(entry)
                if entry.filename == "classes.dex":
                    data = patched_classes_dex(data, work)
                info = zipfile.ZipInfo(entry.filename, date_time=entry.date_time)
                info.compress_type = (zipfile.ZIP_STORED if stored_entry(entry.filename)
                                      else zipfile.ZIP_DEFLATED)
                info.external_attr = entry.external_attr
                output.writestr(info, data)


if __name__ == "__main__":
    main(sys.argv[1], sys.argv[2])
