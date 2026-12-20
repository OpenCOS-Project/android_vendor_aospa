import hashlib
import os
import re
import struct
import sys
import zipfile
import zlib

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


def patch_dex(data, digest, offset, original, replacement):
    if digest is not None and hashlib.sha256(data).hexdigest() != digest:
        raise ValueError("SystemUI donor changed, review the DEX instructions")
    expected = bytes.fromhex(original)
    updated = bytes.fromhex(replacement)
    end = offset + len(expected)
    if data[offset:end] != expected or len(expected) != len(updated):
        raise ValueError(f"Unexpected instruction at 0x{offset:x}")
    dex = bytearray(data)
    dex[offset:end] = updated
    dex[12:32] = hashlib.sha1(dex[32:]).digest()
    struct.pack_into("<I", dex, 8, zlib.adler32(dex[12:]))
    return dex


def default_unset_prevent_mode_switch_to_off(data):
    return patch_dex(data, "a9b590d469b2a2a728297ed40f967f4e6a207b40b5f2b8d4671a3d1b4babc556",
                     0x46C93C, "1212 0f02", "1202 0f02")


def drop_prevent_mode_disable_flags(data):
    return patch_dex(data, None, 0x21518C, "1502 6001", "1302 0000")


def trust_heads_up_overlay(data):
    data = patch_dex(data, "cf10afac0a1474d97b02c7c106ab142587991c29e702115957be8eaa2c619b8e",
                     0x36C57C, "12f0 12f2 1303 e107", "12fd 12fe 130f e107")
    data = patch_dex(data, None, 0x36C58E, "010d 012e 013f", "1400 0002 0020")
    return patch_dex(data, None, 0x36C5D2, "d6aa 0002", "960a 0a00")


def classes_patches(data):
    return patch_dex(trust_heads_up_overlay(data), None,
                     0x51156A, "1210", "1200")


def collapse_notify_on_separate_qs_end_motion(data):
    return patch_dex(data, None, 0x1E3E74, "390e 1100", "0000 0000")


def classes2_patches(data):
    return collapse_notify_on_separate_qs_end_motion(
        drop_prevent_mode_disable_flags(
            default_unset_prevent_mode_switch_to_off(data)))


def skip_falsing_indication_message_startable(data):
    return patch_dex(data, "c97f3a5d06fb87a2e195e6cd6e56b8f1a4e78accd0e3acad1adca32fe3d751ac",
                     0x321F3C, "6300 fb00", "2900 0800")


def redraw_image_wallpaper_with_surface(data):
    data = patch_dex(data, None, 0x468CD0, "6300 ad77 3800 0900", "5b01 a877 2900 0900")
    return patch_dex(data, None, 0x202D04, "5521 a477 3801 0e00 5421 a577",
                     "5421 a877 3801 0a00 2900 0c00")


def mark_wallpaper_drawn_after_post(data):
    data = patch_dex(data, None, 0x1EAE04, "1a02 54a6 1a03 55a6", "1309 0000 5cb9 a477")
    data = patch_dex(data, None, 0x1EAE9C, "6305 ad77", "1309 0000")
    data = patch_dex(data, None, 0x1EAEAA, "5cb9 a477", "0000 0000")
    data = patch_dex(data, None, 0x1EAEB6, "6302 ad77", "1a03 55a6")
    data = patch_dex(data, None, 0x1EAF1E, "630c ad77", "1a02 54a6")
    data = patch_dex(data, None, 0x1EAF5E, "6302 ad77", "1309 0000")
    return patch_dex(data, None, 0x1EAF86, "55bc a477 380c 0900", "5cb9 a477 3809 0900")


def keep_wallpaper_while_surface_attached(data):
    return patch_dex(data, None, 0x202C44,
                     "6300 ad77 1a00 661f 2201 554b 1b02 a823 0100 7020 93fa 2100 "
                     "5432 a177 6e20 9afa 2100 6e10 a0fa 0100 0c01 7120 2a0c 1000",
                     "5430 a877 3900 3a00" + " 0000" * 20)


def classes3_patches(data):
    data = keep_wallpaper_while_surface_attached(skip_falsing_indication_message_startable(data))
    return mark_wallpaper_drawn_after_post(
        redraw_image_wallpaper_with_surface(data))


def main(source, destination):
    patches = {
        "classes.dex": classes_patches,
        "classes2.dex": classes2_patches,
        "classes3.dex": classes3_patches,
    }
    with zipfile.ZipFile(source) as donor, zipfile.ZipFile(destination, "w") as output:
        for entry in donor.infolist():
            data = donor.read(entry)
            patch = patches.pop(entry.filename, None)
            if patch:
                data = patch(data)
            if stored_entry(entry.filename):
                entry.compress_type = zipfile.ZIP_STORED
            output.writestr(entry, data)
    if patches:
        raise ValueError(f"Missing SystemUI dex files: {list(patches)}")


if __name__ == "__main__":
    main(*sys.argv[1:])
