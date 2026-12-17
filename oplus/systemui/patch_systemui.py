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


def reset_qs_state_when_shade_hidden(data):
    data = patch_dex(data, None, 0x536398, "050001000400", "0b0001000600")
    return patch_dex(
        data, None, 0x5363A8,
        "71009bf300000a00380018001a00c2837110a5f300000a0038001000"
        "71005df300000a001b01f14201001a029d801a03088a7140092f2103"
        "71005df300000a001501803f390009005440747d380005006e20420d"
        "10005440747d380005006e206c0d10005440747d380005006e206d0d"
        "10005444597d7210f1f804000e00",
        "54a06a7d380017006e10000d00000a003800110054a0797d12011202"
        "120312041205770679da0000120059a0537d59a0527d54a0747d3800"
        "12001501803f6e20420d10006e206c0d10006e206d0d100054a0597d"
        "7210f1f800000e00" + "0000" * 17)


def classes2_patches(data):
    return reset_qs_state_when_shade_hidden(drop_prevent_mode_disable_flags(
        default_unset_prevent_mode_switch_to_off(data)))


def skip_falsing_indication_message_startable(data):
    return patch_dex(data, "c97f3a5d06fb87a2e195e6cd6e56b8f1a4e78accd0e3acad1adca32fe3d751ac",
                     0x321F3C, "6300 fb00", "2900 0800")


def main(source, destination):
    patches = {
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
