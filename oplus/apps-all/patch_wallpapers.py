import hashlib
import struct
import sys
import zipfile
import zlib


def skip_missing_video_assets(data):
    if hashlib.sha256(data).hexdigest() != "cd8e616e0e8a6f9622725488a6e6870a1493b783f07fdcff85815b60b8c29e89":
        raise ValueError("Review ThemeResourceSaver for this donor")
    dex = bytearray(data)
    empty_uri = "7110 8605 0600 0a00 3800 0c00"
    video_resource = "1a00 dbe2 6e20 55db 0700 0a00 0f00"
    dex[0x709F90:0x709FB0] = bytes.fromhex(empty_uri + video_resource + "0000 0000 0000")
    dex[12:32] = hashlib.sha1(dex[32:]).digest()
    struct.pack_into("<I", dex, 8, zlib.adler32(dex[12:]))
    return dex


def main(source, destination):
    with zipfile.ZipFile(source) as donor, zipfile.ZipFile(destination, "w") as output:
        dex = skip_missing_video_assets(donor.read("classes.dex"))
        for entry in donor.infolist():
            data = dex if entry.filename == "classes.dex" else donor.read(entry)
            output.writestr(entry, data)


if __name__ == "__main__":
    main(*sys.argv[1:])
