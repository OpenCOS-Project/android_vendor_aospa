import os
import subprocess
import sys
import tempfile
import zipfile

WRAPPER = "com/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper.smali"

HOOK = """
    invoke-virtual {p1}, Landroid/hardware/camera2/CameraCharacteristics$Key;->getName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.oplus.supported.cameraid.type"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_opencolor_type

    invoke-direct {p0}, Lcom/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper;->getCameraTypeValue()[I

    move-result-object v0

    return-object v0

    :cond_opencolor_type
"""

METHOD = """
.method private getCameraTypeValue()[I
    .registers 8

    sget-object v0, Lcom/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper;->KEY_CUSTOM_CAMERA_TYPE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-direct {p0, v0}, Lcom/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper;->waitForCameraCharacteristics(Landroid/hardware/camera2/CameraCharacteristics$Key;)V

    iget-object v0, p0, Lcom/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper;->mCameraCharacteristics:Landroid/hardware/camera2/CameraCharacteristics;

    if-nez v0, :cond_chars

    const/4 v0, 0x0

    return-object v0

    :cond_chars
    :try_start_type
    sget-object v1, Lcom/oplus/ocs/camera/producer/info/CameraCharacteristicsWrapper;->KEY_CUSTOM_CAMERA_TYPE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [I
    :try_end_type
    .catch Ljava/lang/Exception; {:try_start_type .. :try_end_type} :catch_type

    if-eqz v1, :cond_infer

    return-object v1

    :catch_type
    move-exception v1

    :cond_infer
    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_rear

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v1, :cond_rear

    const/4 v2, 0x1

    goto :goto_make

    :cond_rear
    invoke-virtual {v0}, Landroid/hardware/camera2/CameraCharacteristics;->getPhysicalCameraIds()Ljava/util/Set;

    move-result-object v1

    if-eqz v1, :cond_pixel

    invoke-interface {v1}, Ljava/util/Set;->size()I

    move-result v1

    const/4 v3, 0x1

    if-le v1, v3, :cond_pixel

    const/4 v0, 0x0

    return-object v0

    :cond_pixel
    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->SENSOR_INFO_PIXEL_ARRAY_SIZE:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Size;

    if-eqz v1, :cond_focal

    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    move-result v1

    const/16 v3, 0x800

    if-gt v1, v3, :cond_focal

    const/4 v0, 0x0

    return-object v0

    :cond_focal
    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->LENS_INFO_AVAILABLE_FOCAL_LENGTHS:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [F

    if-eqz v1, :cond_main

    array-length v3, v1

    if-eqz v3, :cond_main

    const/4 v3, 0x0

    aget v1, v1, v3

    const v3, 0x40400000

    cmpl-float v1, v1, v3

    if-gez v1, :cond_main

    const/4 v2, 0x2

    goto :goto_make

    :cond_main
    const/4 v2, 0x0

    :goto_make
    const/4 v1, 0x1

    new-array v1, v1, [I

    const/4 v3, 0x0

    aput v2, v1, v3

    return-object v1
.end method

"""


def main():
    jar = sys.argv[1] if len(sys.argv) > 1 else os.path.join(
        os.path.dirname(os.path.abspath(__file__)),
        "com.oplus.camera.unit.sdk.jar")
    with tempfile.TemporaryDirectory() as tmp:
        with zipfile.ZipFile(jar) as archive:
            entries = [(info, archive.read(info.filename))
                       for info in archive.infolist()]
            dex = archive.read("classes.dex")
        dex_path = os.path.join(tmp, "classes.dex")
        with open(dex_path, "wb") as output:
            output.write(dex)
        out_dir = os.path.join(tmp, "out")
        subprocess.run(["baksmali", "disassemble", dex_path, "-o", out_dir],
                       check=True)
        smali_path = os.path.join(out_dir, WRAPPER)
        with open(smali_path) as source:
            text = source.read()
        if "getCameraTypeValue" in text:
            print("already patched")
            return
        if text.count("\n    .line 493\n") != 1:
            raise ValueError("get(Key) anchor not found")
        text = text.replace("\n    .line 493\n",
                            "\n" + HOOK + "\n    .line 493\n", 1)
        anchor = ".method public get()Landroid/hardware/camera2/CameraCharacteristics;"
        if text.count(anchor) != 1:
            raise ValueError("method anchor not found")
        text = text.replace(anchor, METHOD + anchor, 1)
        with open(smali_path, "w") as output:
            output.write(text)
        new_dex = os.path.join(tmp, "new.dex")
        subprocess.run(["smali", "assemble", out_dir, "-o", new_dex],
                       check=True)
        with open(new_dex, "rb") as source:
            dex = source.read()
        tmp_jar = jar + ".tmp"
        with zipfile.ZipFile(tmp_jar, "w", zipfile.ZIP_DEFLATED) as archive:
            for info, data in entries:
                if info.filename == "classes.dex":
                    data = dex
                new_info = zipfile.ZipInfo(info.filename, info.date_time)
                new_info.external_attr = info.external_attr
                new_info.create_system = info.create_system
                new_info.compress_type = info.compress_type
                archive.writestr(new_info, data)
        os.replace(tmp_jar, jar)
        print("patched " + jar)


if __name__ == "__main__":
    main()
