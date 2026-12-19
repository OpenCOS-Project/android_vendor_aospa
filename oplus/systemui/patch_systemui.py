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


def reassert_separate_qs_expand_state(data):
    return patch_dex(data, "cf10afac0a1474d97b02c7c106ab142587991c29e702115957be8eaa2c619b8e",
                     0x4CA740, "3805 a700", "3805 a100")


def classes_patches(data):
    return patch_dex(reassert_separate_qs_expand_state(data), None,
                     0x51156A, "1210", "1200")


def restore_shade_alpha_on_qs_open(data):
    data = patch_dex(data, None, 0x2777D8, "3221 3700", "0000 0000")
    data = patch_dex(data, None, 0x1E3674, "3331 0300", "2803 0000")
    return patch_dex(data, None, 0x1E369A, "3801 0600", "2806 0000")


def collapse_notify_on_separate_qs_end_motion(data):
    return patch_dex(data, None, 0x1E3E74, "390e 1100", "0000 0000")


def keep_fraction_listeners_on_reset(data):
    return patch_dex(data, None, 0x53641E, "7210 f1f8 0400", "0000 0000 0000")


def classes2_patches(data):
    return keep_fraction_listeners_on_reset(collapse_notify_on_separate_qs_end_motion(
        restore_shade_alpha_on_qs_open(drop_prevent_mode_disable_flags(
            default_unset_prevent_mode_switch_to_off(data)))))


def skip_falsing_indication_message_startable(data):
    return patch_dex(data, "c97f3a5d06fb87a2e195e6cd6e56b8f1a4e78accd0e3acad1adca32fe3d751ac",
                     0x321F3C, "6300 fb00", "2900 0800")


def main(source, destination):
    patches = {
        "classes.dex": classes_patches,
        "classes2.dex": classes2_patches,
        "classes3.dex": skip_falsing_indication_message_startable,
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
