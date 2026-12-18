import io
import os
import re
import zipfile
from pathlib import Path

from PIL import Image

ROOT = Path(__file__).resolve().parents[2]
APK = ROOT / "oplus/apps-all/apks/com.android.contacts.apk"
ICONS = {
    "res/drawable-xxhdpi-v4/ic_launcher_dialer.webp":
        ROOT / "oplus/assets/my_product/media/theme/uxicons/hdpi/com.android.contacts/dialer_peb.png",
    "res/drawable-xxhdpi-v4/ic_launcher_contacts.webp":
        ROOT / "oplus/assets/my_product/media/theme/uxicons/hdpi/com.android.contacts/peb.png",
}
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


def webp_bytes(path):
    buffer = io.BytesIO()
    Image.open(path).convert("RGBA").save(buffer, "WEBP", lossless=True)
    return buffer.getvalue()


def main():
    replacements = {name: webp_bytes(path) for name, path in ICONS.items()}
    temporary = APK.with_suffix(".apk.tmp")
    with zipfile.ZipFile(APK) as donor, zipfile.ZipFile(temporary, "w") as output:
        for entry in donor.infolist():
            data = replacements.pop(entry.filename, None)
            if data is None:
                data = donor.read(entry)
            entry.compress_type = (zipfile.ZIP_STORED if stored_entry(entry.filename)
                                   else zipfile.ZIP_DEFLATED)
            output.writestr(entry, data)
    if replacements:
        raise ValueError(f"Missing icon entries: {list(replacements)}")
    temporary.replace(APK)


if __name__ == "__main__":
    main()
