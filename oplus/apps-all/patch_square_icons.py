import io
import os
import re
import zipfile
from pathlib import Path

from PIL import Image, ImageChops

ROOT = Path(__file__).resolve().parents[2]
APKS = ROOT / "oplus/apps-all/apks"
MASK = ROOT / "oplus/assets/my_product/media/theme/uxicons/hdpi/com.android.contacts/dialer_peb.png"
TARGETS = {
    "com.oplus.aipaper.apk": ["res/S5.png"],
    "com.oplus.ocar.apk": ["res/QGS.webp"],
    "com.nearme.gamecenter.apk": ["res/mipmap-xhdpi-v4/ic_launcher_nearme_gamecenter.png"],
    "com.oplus.consumerIRApp.apk": ["res/vL.webp"],
    "com.oplus.tips.apk": ["res/Hx.webp"],
    "com.android.incallui.apk": ["res/drawable-xxhdpi-v4/incall_ic_launcher.webp"],
    "com.android.phone.apk": ["res/q3.webp"],
    "com.oplus.logtrial.apk": ["res/c-.webp", "res/Qp.webp", "res/b7.webp"],
    "../../setupwizard/OplusBootReg.apk": ["res/ZC.webp"],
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


def masked_bytes(data, name, mask_alpha):
    image = Image.open(io.BytesIO(data)).convert("RGBA")
    mask = mask_alpha.resize(image.size, Image.LANCZOS)
    image.putalpha(ImageChops.multiply(image.getchannel("A"), mask))
    buffer = io.BytesIO()
    if name.lower().endswith(".webp"):
        image.save(buffer, "WEBP", lossless=True)
    else:
        image.save(buffer, "PNG")
    return buffer.getvalue()


def main():
    mask_alpha = Image.open(MASK).convert("RGBA").getchannel("A")
    for apk_name, entries in TARGETS.items():
        apk = APKS / apk_name
        replacements = set(entries)
        temporary = apk.with_suffix(".apk.tmp")
        with zipfile.ZipFile(apk) as donor, zipfile.ZipFile(temporary, "w") as output:
            for entry in donor.infolist():
                data = donor.read(entry)
                if entry.filename in replacements:
                    data = masked_bytes(data, entry.filename, mask_alpha)
                    replacements.remove(entry.filename)
                entry.compress_type = (zipfile.ZIP_STORED if stored_entry(entry.filename)
                                       else zipfile.ZIP_DEFLATED)
                output.writestr(entry, data)
        if replacements:
            temporary.unlink()
            raise ValueError(f"Missing icon entries in {apk_name}: {sorted(replacements)}")
        temporary.replace(apk)
        print(apk_name, entries)


if __name__ == "__main__":
    main()
