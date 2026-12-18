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

ANCHOR = """    invoke-direct {p0}, Lcom/oplus/settings/widget/preference/AboutDeviceOtaUpdatePreference;->updateOsVersion()V
"""

INJECT = ANCHOR + """
    iget-object v0, p0, Lcom/oplus/settings/widget/preference/AboutDeviceOtaUpdatePreference;->mUpdateTxt:Landroid/widget/TextView;

    if-eqz v0, :cond_build_status_done

    const-string/jumbo v1, "ro.build.status"

    const-string v2, "Test"

    invoke-static {v1, v2}, Landroid/os/SystemProperties;->get(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v2

    if-eqz v2, :cond_build_status_empty

    invoke-interface {v2}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_build_status_done

    goto :cond_build_status_build

    :cond_build_status_empty
    const-string v2, ""

    :cond_build_status_build
    const v3, -0x9e9e9f

    const-string v5, "Official"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_build_status_unofficial

    const v3, -0xe35301

    goto :cond_build_status_color

    :cond_build_status_unofficial
    const-string v5, "Unofficial"

    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_build_status_color

    const v3, -0x10000

    :cond_build_status_color
    new-instance v5, Landroid/text/SpannableStringBuilder;

    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    invoke-virtual {v5, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v6

    new-instance v7, Landroid/text/style/ForegroundColorSpan;

    invoke-direct {v7, v3}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    const/4 v3, 0x0

    const/16 v8, 0x21

    invoke-virtual {v5, v7, v3, v6, v8}, Landroid/text/SpannableStringBuilder;->setSpan(Ljava/lang/Object;III)V

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v1, :cond_build_status_set

    const-string v1, "\\n"

    invoke-virtual {v5, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    invoke-virtual {v5, v2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_build_status_set
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setSingleLine(Z)V

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setMaxLines(I)V

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    :cond_build_status_done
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
    target = work / "smali/com/oplus/settings/widget/preference/AboutDeviceOtaUpdatePreference.smali"
    text = target.read_text()
    assert text.count(ANCHOR) == 1
    assert "cond_build_status_done" not in text
    header = ".method public onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V\n    .registers 9\n"
    assert text.count(header) == 1
    text = text.replace(header, header.replace(".registers 9", ".registers 11"), 1)
    text = text.replace(ANCHOR, INJECT, 1)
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
