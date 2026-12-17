import hashlib
import os
import re
import sys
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


def entry_hashes(path):
    with zipfile.ZipFile(path) as apk:
        return [(entry.filename, hashlib.sha256(apk.read(entry)).hexdigest())
                for entry in apk.infolist()]


def repack(path):
    with zipfile.ZipFile(path) as apk:
        entries = apk.infolist()
        changed = sum(1 for entry in entries
                      if stored_entry(entry.filename)
                      and entry.compress_type != zipfile.ZIP_STORED)
        if not changed:
            return 0
        before = [(entry.filename, hashlib.sha256(apk.read(entry)).hexdigest())
                  for entry in entries]
        tmp = path + ".tmp"
        with zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as output:
            for entry in entries:
                data = apk.read(entry)
                info = zipfile.ZipInfo(entry.filename, entry.date_time)
                info.external_attr = entry.external_attr
                info.create_system = entry.create_system
                info.compress_type = (zipfile.ZIP_STORED
                                      if stored_entry(entry.filename)
                                      else entry.compress_type)
                output.writestr(info, data)
    if entry_hashes(tmp) != before:
        os.remove(tmp)
        raise ValueError(f"Entry contents changed while repacking {path}")
    os.replace(tmp, path)
    return changed


def main(root):
    apks = []
    for dirpath, _, filenames in os.walk(root):
        for filename in filenames:
            if filename.endswith(".apk"):
                apks.append(os.path.join(dirpath, filename))
    affected = 0
    entries = 0
    for path in sorted(apks):
        changed = repack(path)
        if changed:
            affected += 1
            entries += changed
            print(f"{os.path.relpath(path, root)}: {changed}")
    print(f"apks={len(apks)} affected={affected} entries_stored={entries}")


if __name__ == "__main__":
    main(sys.argv[1] if len(sys.argv) > 1
         else os.path.dirname(os.path.abspath(__file__)))
