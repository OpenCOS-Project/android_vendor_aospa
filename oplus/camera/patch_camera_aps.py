import os
import subprocess
import sys
import tempfile
import zipfile

TARGET = "com/oplus/ocs/camera/appinterface/adapter/CameraUnitAlgoSwitchConfig.smali"
OLD = """    invoke-static {}, Lcom/oplus/ocs/camera/appinterface/adapter/CameraAlgoSwitchConfig;->getApsVersion()I

    .line 2
    .line 3
    .line 4
    move-result v0
"""
NEW = """    const/4 v0, 0x3
"""

def main():
    apk = sys.argv[1]
    with tempfile.TemporaryDirectory() as tmp:
        with zipfile.ZipFile(apk) as archive:
            entries = [(info, archive.read(info.filename)) for info in archive.infolist()]
            dex = archive.read("classes23.dex")
        dex_path = os.path.join(tmp, "classes23.dex")
        with open(dex_path, "wb") as output:
            output.write(dex)
        out_dir = os.path.join(tmp, "out")
        subprocess.run(["baksmali", "disassemble", dex_path, "-o", out_dir], check=True)
        smali_path = os.path.join(out_dir, TARGET)
        with open(smali_path) as source:
            text = source.read()
        if NEW in text and OLD not in text:
            print("already patched")
            return
        if text.count(OLD) != 1:
            raise ValueError("getApsVersion anchor not found")
        text = text.replace(OLD, NEW, 1)
        with open(smali_path, "w") as output:
            output.write(text)
        new_dex = os.path.join(tmp, "new.dex")
        subprocess.run(["smali", "assemble", out_dir, "-o", new_dex], check=True)
        with open(new_dex, "rb") as source:
            dex = source.read()
        tmp_apk = apk + ".tmp"
        with zipfile.ZipFile(tmp_apk, "w", zipfile.ZIP_DEFLATED) as archive:
            for info, data in entries:
                if info.filename == "classes23.dex":
                    data = dex
                new_info = zipfile.ZipInfo(info.filename, info.date_time)
                new_info.external_attr = info.external_attr
                new_info.create_system = info.create_system
                new_info.compress_type = info.compress_type
                archive.writestr(new_info, data)
        os.replace(tmp_apk, apk)
        print("patched " + apk)

if __name__ == "__main__":
    main()
