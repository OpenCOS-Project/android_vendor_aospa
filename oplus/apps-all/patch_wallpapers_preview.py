import hashlib, os, pathlib, re, subprocess, tempfile, zipfile
MEDIA = {".aac",".amr",".avi",".awb",".flac",".imy",".m2ts",".m4a",".mid",".midi",".mkv",".mov",".mp3",".mp4",".mpeg",".mpg",".mxmf",".ogg",".opus",".rtttl",".ts",".wav",".webm",".wma",".wmv",".xmf",".3gp"}
def stored(name):
    low = name.lower()
    return low == "resources.arsc" or low.endswith(".so") or re.match(r"res/raw[^/]*/", low) is not None or os.path.splitext(low)[1] in MEDIA
apk = pathlib.Path.home()/"hydrogenc-lo/vendor/aospa/oplus/apps-all/apks/com.oplus.wallpapers.apk"
with tempfile.TemporaryDirectory() as tmp:
    work = pathlib.Path(tmp)
    with zipfile.ZipFile(apk) as z:
        infos = z.infolist()
        data = {i.filename: z.read(i) for i in infos}
    (work/"in.dex").write_bytes(data["classes.dex"])
    subprocess.run(["baksmali","d","-a","28",str(work/"in.dex"),"-o",str(work/"smali")], check=True)
    target = work/"smali/com/oplus/wallpapers/themes/edit/ThemeEditActivity$dismissLoading$1.smali"
    text = target.read_text()
    edits = [
        ("# instance fields\n.field final synthetic this$0:Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity;",
         "# instance fields\n.field private initialPageHandled:Z\n\n.field final synthetic this$0:Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity;"),
    ]
    anchor = "    .line 47\n    :cond_1f3\n"
    inject = """    iget-boolean v0, p0, Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity$dismissLoading$1;->initialPageHandled:Z

    if-nez v0, :cond_1f3

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity$dismissLoading$1;->initialPageHandled:Z

    iget-object v1, p0, Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity$dismissLoading$1;->this$0:Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity;

    invoke-virtual {v1}, Landroid/app/Activity;->isFinishing()Z

    move-result v2

    if-nez v2, :cond_225

    invoke-virtual {v1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v2

    if-nez v2, :cond_225

    invoke-static {v1}, Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity;->E1(Lcom/oplus/wallpapers/themes/edit/ThemeEditActivity;)Lcom/oplus/wallpapers/business/themeedit/mvvm/viewmodel/ViewModelAggr;

    move-result-object v1

    if-eqz v1, :cond_225

    invoke-virtual {v1}, Lcom/oplus/wallpapers/business/themeedit/mvvm/viewmodel/ViewModelAggr;->N()Lcom/oplus/wallpapers/arch/core/edit/function/FunctionScene;

    move-result-object v2

    sget-object v3, Lcom/oplus/wallpapers/arch/core/edit/function/FunctionScene;->LOCK:Lcom/oplus/wallpapers/arch/core/edit/function/FunctionScene;

    if-ne v2, v3, :cond_1f3

    invoke-virtual {v1}, Lcom/oplus/wallpapers/business/themeedit/mvvm/viewmodel/ViewModelAggr;->x2()Z

    move-result v2

    if-nez v2, :cond_225

    invoke-virtual {v1}, Lcom/oplus/wallpapers/business/themeedit/mvvm/viewmodel/ViewModelAggr;->M2()Z

    move-result v2

    if-nez v2, :cond_225

    sget-object v2, Lcom/oplus/wallpapers/business/themeedit/mvvm/eventhelper/k;->INSTANCE:Lcom/oplus/wallpapers/business/themeedit/mvvm/eventhelper/k;

    invoke-virtual {v2, v1, v0, v3}, Lcom/oplus/wallpapers/business/themeedit/mvvm/eventhelper/k;->a(Lcom/oplus/wallpapers/business/themeedit/mvvm/viewmodel/ViewModelAggr;ILcom/oplus/wallpapers/arch/core/edit/function/FunctionScene;)V

    goto :cond_225

"""
    edits.append((anchor, inject + anchor))
    for old, new in edits:
        assert text.count(old) == 1, old[:80]
        text = text.replace(old, new, 1)
    target.write_text(text)
    subprocess.run(["smali","a","-a","28",str(work/"smali"),"-o",str(work/"out.dex")], check=True)
    data["classes.dex"] = (work/"out.dex").read_bytes()
    out = work/"out.apk"
    with zipfile.ZipFile(out, "w") as z:
        for i in infos:
            info = zipfile.ZipInfo(i.filename, date_time=i.date_time)
            info.compress_type = zipfile.ZIP_STORED if stored(i.filename) else zipfile.ZIP_DEFLATED
            info.external_attr = i.external_attr
            z.writestr(info, data[i.filename])
    apk.write_bytes(out.read_bytes())
    print("ok", hashlib.sha256(data["classes.dex"]).hexdigest())
