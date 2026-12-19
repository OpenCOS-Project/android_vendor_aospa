import pathlib, subprocess, tempfile, zipfile
root = pathlib.Path.home()/"hydrogenc-lo/vendor/aospa/oplus"
jar = root/"oplus-framework.jar"
with tempfile.TemporaryDirectory() as tmp:
    work = pathlib.Path(tmp)
    with zipfile.ZipFile(jar) as z:
        names = z.namelist()
        data = {n: z.read(n) for n in names}
    (work/"classes.dex").write_bytes(data["classes.dex"])
    subprocess.run(["baksmali", "d", "-a", "28", str(work/"classes.dex"), "-o", str(work/"smali")], check=True)
    target = work/"smali/com/oplus/multiuser/IOplusMultiUserManager$Default.smali"
    text = target.read_text()
    old = "    const/4 v0, 0x0\n\n    return v0\n.end method\n\n.method public getStudyUserId()I"
    assert text.count(old) == 1
    target.write_text(text.replace(old, old.replace("const/4 v0, 0x0", "const/16 v0, -0x2710"), 1))
    subprocess.run(["smali", "a", "-a", "28", str(work/"smali"), "-o", str(work/"classes-fixed.dex")], check=True)
    data["classes.dex"] = (work/"classes-fixed.dex").read_bytes()
    out = work/"oplus-framework.jar"
    with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
        for n in names:
            z.writestr(n, data[n])
    jar.write_bytes(out.read_bytes())
print("ok")
