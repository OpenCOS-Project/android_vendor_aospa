import hashlib
import struct
import sys
import zipfile
import zlib


def patch_ramdump(data):
    if hashlib.sha256(data).hexdigest() != "ba75419f2eb72609dfa336f173a0919e6c4c011dba4082fa1b772f6fceed5e76":
        raise ValueError("Atlas donor changed, review OplusRamDump")
    dex = bytearray(data)
    for start in (0x3875E, 0x389EA):
        dex[start:start + 16] = bytes(16)
        dex[start + 20:start + 30] = bytes(10)
        dex[start + 96:start + 102] = bytes(6)
    dex[12:32] = hashlib.sha1(dex[32:]).digest()
    struct.pack_into("<I", dex, 8, zlib.adler32(dex[12:]))
    return dex


def main(source, destination):
    with zipfile.ZipFile(source) as donor, zipfile.ZipFile(destination, "w") as output:
        dex = patch_ramdump(donor.read("classes.dex"))
        for entry in donor.infolist():
            data = dex if entry.filename == "classes.dex" else donor.read(entry)
            output.writestr(entry, data)


if __name__ == "__main__":
    main(*sys.argv[1:])
