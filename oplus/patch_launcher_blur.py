import hashlib
import pathlib
import subprocess
import tempfile
import zipfile

apk = pathlib.Path(__file__).with_name("OplusLauncher.apk")
base = "Lcom/oplus/posteffect/drawable/a;"
layer = "Lcom/android/launcher3/uioverrides/states/blurdrawable/BlurTransitionDrawable;"

with tempfile.TemporaryDirectory(dir=apk.parent) as tmp:
    work = pathlib.Path(tmp)
    dex = "classes2.dex"
    with zipfile.ZipFile(apk) as src:
        src.extract(dex, work)
        digest = hashlib.sha256((work / dex).read_bytes()).hexdigest()
        if digest != "2dcca367c86f93d8d18b014055bca15610d46df2387e31a51d8cd03ba620df3d":
            raise SystemExit("Unexpected Launcher classes2.dex")
        subprocess.run(["baksmali", "d", "-a", "28", dex, "-o", "smali"], cwd=work, check=True)
        target = work / "smali/com/oplus/posteffect/drawable/a.smali"
        text = target.read_text()

        def insert(text, method, anchor, code):
            start = text.index(".method public final " + method)
            end = text.index(".end method", start)
            pos = text.index(anchor, start, end)
            return text[:pos] + code + text[pos:]

        pos = text.index(".field public A:Z")
        text = text[:pos] + ".field private mCornerRadius:F\n\n" + text[pos:]
        text = insert(text, "c(Luh2;)V", f"    iget-boolean v3, p0, {base}->M:Z", f"""    iget v3, p1, Luh2;->b:F
    iput v3, p0, {base}->mCornerRadius:F

""")
        text = insert(text, "g(Z)V", "    invoke-virtual {p1}, Landroid/graphics/Path;->isEmpty()Z", f"""    iget v1, p0, {base}->mCornerRadius:F
    const/4 v2, 0x0
    cmpl-float v2, v1, v2
    if-lez v2, :original_path
    invoke-virtual {{p0}}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;
    move-result-object v2
    instance-of v3, v2, {layer}
    if-eqz v3, :original_path
    check-cast v2, {layer}
    invoke-virtual {{v2}}, {layer}->getType()I
    move-result v2
    const/4 v3, 0x2
    if-eq v2, v3, :rounded_path
    const/16 v3, 0xc
    if-ne v2, v3, :original_path

    :rounded_path
    iget-object v2, p0, {base}->p:Landroid/graphics/RectF;
    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;
    invoke-virtual {{p1, v2, v1, v1, v3}}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Path$Direction;)V

    :original_path
""")
        target.write_text(text)
        subprocess.run(["smali", "a", "-j", "1", "-a", "28", "smali", "-o", "out.dex"], cwd=work, check=True)
        with zipfile.ZipFile(work / "out.apk", "w") as out:
            for entry in src.infolist():
                data = (work / "out.dex").read_bytes() if entry.filename == dex else src.read(entry)
                out.writestr(entry, data)
    (work / "out.apk").replace(apk)
