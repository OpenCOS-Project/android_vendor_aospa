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
    target = work / "smali/com/oplus/settings/feature/deviceinfo/controller/RamInfoPreferenceController.smali"
    text = target.read_text()
    old = """.method public displayPreference(Landroidx/preference/PreferenceScreen;)V
    .registers 3
"""
    new = """.method public displayPreference(Landroidx/preference/PreferenceScreen;)V
    .registers 4
"""
    assert old in text
    text = text.replace(old, new)
    anchor = """    if-eqz p1, :cond_4e
"""
    inject = anchor + """
    iget-object v0, p0, Lcom/android/settingslib/core/AbstractPreferenceController;->mContext:Landroid/content/Context;

    invoke-static {v0}, Lcom/oplus/settings/feature/deviceinfo/controller/RamInfoPreferenceController;->getRamText(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Lcom/oplus/settings/widget/preference/SettingJumpPreference;->setStatusText1(Ljava/lang/CharSequence;Z)V
"""
    assert anchor in text
    text = text.replace(anchor, inject, 1)
    target.write_text(text)
    out = work / "classes-patched.dex"
    subprocess.run(["smali", "assemble", str(work / "smali"), "-o", str(out)],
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
