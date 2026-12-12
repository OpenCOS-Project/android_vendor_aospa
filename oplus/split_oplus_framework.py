#!/usr/bin/env python3
import os
import sys
import zipfile

def main():
    base = os.path.dirname(os.path.abspath(__file__))
    src = sys.argv[1] if len(sys.argv) > 1 else os.path.join(base, "oplus-framework.jar")
    with zipfile.ZipFile(src) as zin:
        dexes = [n for n in zin.namelist() if n.endswith(".dex")]
        if dexes != ["classes.dex", "classes2.dex"]:
            raise SystemExit(f"unexpected dex entries: {dexes}")
        first = zin.read("classes.dex")
        second = zin.read("classes2.dex")
    tmp = os.path.join(base, "oplus-framework.jar.tmp")
    with zipfile.ZipFile(tmp, "w", zipfile.ZIP_DEFLATED) as zout:
        zout.writestr("classes.dex", first)
    os.replace(tmp, os.path.join(base, "oplus-framework.jar"))
    with zipfile.ZipFile(os.path.join(base, "oplus-framework2.jar"), "w",
                         zipfile.ZIP_DEFLATED) as zout:
        zout.writestr("classes.dex", second)
    print("wrote oplus-framework.jar (classes.dex) and oplus-framework2.jar (classes2.dex)")

if __name__ == "__main__":
    main()
