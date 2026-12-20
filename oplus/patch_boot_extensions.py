import argparse
import re
from pathlib import Path


def replace_once(path, original, replacement):
    source = path.read_text()
    if source.count(original) != 1:
        raise ValueError(f"Unexpected donor code in {path}: {original}")
    path.write_text(source.replace(original, replacement))


def add_interface(root, name, methods, extra=""):
    path = root / (name + ".smali")
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("x") as output:
        output.write(f".class public interface abstract L{name};\n.super Ljava/lang/Object;\n")
        output.write(extra)
        for signature in sorted(methods):
            result = signature.split(")")[1][0]
            if result == "V":
                body = ".locals 0\n    return-void"
            elif result in "JD":
                body = ".locals 2\n    const-wide/16 v0, 0x0\n    return-wide v0"
            else:
                opcode = "return-object" if result in "L[" else "return"
                body = f".locals 1\n    const/4 v0, 0x0\n    {opcode} v0"
            output.write(f"\n.method public blacklist {signature}\n    {body}\n.end method\n")


def add_communication_interfaces(first, second):
    names = ["Adapter", "AdapterSoc", "DeviceSoc", "A2dpSoc", "GattSoc", "HeadsetSoc", "LeAudioSoc"]
    implementations = [f"android/bluetooth/Bluetooth{name}Ext" for name in names]
    implementations.extend(["com/android/ims/ImsCallExt", "com/android/ims/ImsManagerExt"])
    for name in implementations:
        source = (first / (name + "Impl.smali")).read_text()
        interface = re.search(r"^\.implements L([^;]+);", source, re.M)[1]
        methods = [line.split()[-1] for line in source.splitlines()
                   if line.startswith(".method public ") and " static " not in line
                   and " constructor " not in line and " synthetic " not in line]
        if not methods or not interface.endswith("Ext"):
            raise ValueError(name)
        add_interface(second, interface, methods)

    phone = "com/android/internal/telephony/imsphone/IOplusImsPhone"
    source = (first / "com/oplus/internal/telephony/imsphone/ImsPhoneExt.smali").read_text()
    methods = set(re.findall(r"invoke-interface .* L" + phone + r";->(\S+)", source))
    if len(methods) != 5:
        raise ValueError(phone)
    add_interface(second, phone, methods, f"""
.implements Lcom/android/internal/telephony/common/IOplusCommonFeature;
.field public static final blacklist DEFAULT:L{phone};

.method static constructor blacklist <clinit>()V
    .locals 1
    new-instance v0, L{phone}$Default;
    invoke-direct {{v0}}, L{phone}$Default;-><init>()V
    sput-object v0, L{phone};->DEFAULT:L{phone};
    return-void
.end method
""")
    (second / (phone + "$Default.smali")).write_text(f""".class final L{phone}$Default;
.super Ljava/lang/Object;
.implements L{phone};

.method constructor blacklist <init>()V
    .locals 0
    invoke-direct {{p0}}, Ljava/lang/Object;-><init>()V
    return-void
.end method
""")
    cast = "    check-cast v0, Lcom/soc/bt/BluetoothLeCallControl;"
    replace_once(first / "android/bluetooth/BluetoothAdapterSocExtImpl.smali", cast,
                 """    instance-of v0, p2, Lcom/soc/bt/BluetoothLeCallControl;
    if-eqz v0, :goto_a
    move-object v0, p2
""" + cast)


def patch_animators(first, second):
    view = second / "com/oplus/view"
    target = '.source "ITarget.java"'
    replace_once(view / "ITarget.smali", target, target + """
.implements Lcom/oplus/view/OplusAnimatorFallback$Target;""")
    factory = view / "OplusRenderNodeAnimator.smali"
    flag = "Lcom/oplus/view/OplusRenderNodeAnimator;->sValueAnimatorUnavailable:Z"
    field = ".field private blacklist mOplusRenderNodeAnimator:Landroid/view/OplusRenderNodeAnimator;"
    replace_once(factory, field, ".field private static volatile blacklist sValueAnimatorUnavailable:Z\n" + field)
    for method, fallback in (
        ("createRenderValueAnimator", "    return-object p0"),
        ("createRtAnimator", """    new-instance v0, Lcom/oplus/view/OplusAnimatorFallback;
    invoke-direct {v0, p0}, Lcom/oplus/view/OplusAnimatorFallback;-><init>(Lcom/oplus/view/OplusAnimatorFallback$Target;)V
    return-object v0"""),
    ):
        source = factory.read_text()
        start = source.index("    new-instance v0, Landroid/view/OplusRenderValueAnimator;",
                             source.index(" " + method + "("))
        end = source.index("    return-object v0", start)
        body = source[start:end]
        replace_once(factory, body + "    return-object v0", f"""    sget-boolean v0, {flag}
    if-nez v0, :fallback
    :try_native
{body}    :end_native
    .catch Ljava/lang/UnsatisfiedLinkError; {{:try_native .. :end_native}} :unsupported
    return-object v0

    :unsupported
    move-exception v0
    const/4 v0, 0x1
    sput-boolean v0, {flag}
    :fallback
{fallback}""")
    original = """    .line 606
    instance-of v0, p0, Landroid/view/OplusRenderValueAnimator;"""
    replace_once(factory, original, """    instance-of v0, p0, Lcom/oplus/view/OplusAnimatorFallback;
    if-eqz v0, :native_target
    check-cast p0, Lcom/oplus/view/OplusAnimatorFallback;
    invoke-virtual {p0, p1}, Lcom/oplus/view/OplusAnimatorFallback;->animateToFinalPosition(F)V
    return-void

    :native_target
""" + original)
    callback = "    invoke-direct {p0, v3}, Lcom/oplus/rtscroll/animator/ScrollAnimator;->setAnimatorCallback(Landroid/animation/Animator;)V"
    replace_once(first / "com/oplus/rtscroll/animator/ScrollAnimator.smali", callback,
                 """    instance-of v4, v3, Landroid/view/OplusRenderNodeAnimator;
    if-nez v4, :native_scroll
    return v1

    :native_scroll
""" + callback)


def patch_native_loads(first, second):
    load = "Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V"
    literal = re.compile(r'(const-string(?:/jumbo)? (v\d+), )"[^"]+"(?=\s+invoke-static \{\2\}, '
                         + re.escape(load) + ')')
    initializer = re.compile(
        r"^\.method static constructor blacklist <clinit>\(\)V\n    \.registers (\d+)", re.M)
    gaussian = first / "com/oplus/launcher/graphic/GaussianBlur.smali"
    uah = second / "com/oplus/uah/UAHPerfManager.smali"
    counts = {"oplus_compat_jni": 0, "UahPerf_Jni": 0}
    for root in (first, second):
        for package in ("android", "com/oplus"):
            for path in (root / package).rglob("*.smali"):
                source = path.read_text()
                natives = re.findall(r"^\.method .*\bnative ", source, re.M)
                if not natives or path == gaussian:
                    continue
                library = "UahPerf_Jni" if path == uah else "oplus_compat_jni"
                counts[library] += len(natives)
                source, replaced = literal.subn(r'\g<1>"' + library + '"', source)
                if replaced != source.count(load):
                    raise ValueError(f"Unexpected library load in {path}")
                init = initializer.search(source)
                if init and load in source[init.end():source.index(".end method", init.end())]:
                    path.write_text(source)
                    continue
                body = f'\n\n    const-string/jumbo v0, "{library}"\n\n    invoke-static {{v0}}, {load}'
                if init:
                    end = init.end()
                    source = source[:init.start(1)] + str(max(1, int(init[1]))) + body + source[end:]
                else:
                    if "<clinit>()V" in source:
                        raise ValueError(path)
                    source += ("\n.method static constructor blacklist <clinit>()V\n"
                               "    .registers 1" + body + "\n\n    return-void\n.end method\n")
                path.write_text(source)
    if counts != {"oplus_compat_jni": 244, "UahPerf_Jni": 8}:
        raise ValueError(f"Review the JNI entry points for this donor: {counts}")

    hook = first / "com/android/internal/os/ZygoteInitExtImpl.smali"
    replace_once(hook, f'''    const-string/jumbo v0, "oplushwui_jni"

    invoke-static {{v0}}, {load}

    .line 36
    const-string v0, "SchedAssistJni"''', '    const-string/jumbo v0, "oplus_compat_jni"')
    flag = ".field private static volatile blacklist sValueAnimatorUnavailable:Z"
    replace_once(second / "com/oplus/view/OplusRenderNodeAnimator.smali", flag, flag + " = true")
    replace_once(first / "android/view/OSpringInterpolator.smali",
                 ".annotation runtime Landroid/graphics/animation/HasNativeInterpolator;\n.end annotation", "")


def patch_default_collections(first, second):
    kinds = {"List": "ArrayList", "Set": "HashSet", "Map": "HashMap",
             "Collection": "ArrayList"}
    pattern = re.compile(
        r"(^\.method [^\n]*\)Ljava/util/(List|Set|Map|Collection);\n"
        r"(?:(?!^\.end method).)*?^    )const/4 (v\d+), 0x0\n(\n    return-object \3$)",
        re.M | re.S)
    total = 0
    for root in (first, second):
        for path in root.rglob("*$Default.smali"):
            source = path.read_text()

            def replace(match):
                return (match[1] + f"new-instance {match[3]}, Ljava/util/{kinds[match[2]]};\n\n"
                        f"    invoke-direct {{{match[3]}}}, Ljava/util/{kinds[match[2]]};-><init>()V"
                        + match[4])

            source, replaced = pattern.subn(replace, source)
            if replaced:
                total += replaced
                path.write_text(source)
    if total != 101:
        raise ValueError(f"Review the default collection entry points for this donor: {total}")


def patch_wifi_service_fallback(first, second):
    default = "Landroid/net/wifi/IOplusWifiManager$Default;"
    lookup = ("invoke-static {v0}, Landroid/net/wifi/IOplusWifiManager$Stub;->"
              "asInterface(Landroid/os/IBinder;)Landroid/net/wifi/IOplusWifiManager;\n\n"
              "    move-result-object v0\n\n    ")
    for relative in ("android/net/wifi/OplusWifiManager.smali",
                     "android/net/wifi/oplus/p2p/OplusWifiP2pManager.smali"):
        path = first / relative
        source = path.read_text()
        pattern = re.compile(re.escape(lookup) + r"(iput-object v0, p0, L[^;]+;->mService:"
                             r"Landroid/net/wifi/IOplusWifiManager;\n\n    \.line \d+\n"
                             r"    return-void\n\.end method)")
        source, replaced = pattern.subn(
            lookup + "if-nez v0, :cond_wifi_service\n\n"
            f"    new-instance v0, {default}\n\n"
            f"    invoke-direct {{v0}}, {default}-><init>()V\n\n"
            "    :cond_wifi_service\n    " + r"\1", source)
        if replaced != 1:
            raise ValueError(f"Unexpected wifi constructor in {path}: {replaced}")
        path.write_text(source)

    manager = first / "android/net/wifi/OplusWifiManager.smali"
    source = manager.read_text()
    start = source.index(".method public notifyBatteryInfoChanged(II)V")
    end = source.index(".end method", start)
    body = source[start:end]
    original = ("    :try_start_0\n    iget-object v0, p0, "
                "Landroid/net/wifi/OplusWifiManager;->mService:"
                "Landroid/net/wifi/IOplusWifiManager;\n\n    if-nez v0, :cond_16\n")
    if body.count(original) != 1:
        raise ValueError("Unexpected notifyBatteryInfoChanged service check")
    body = body.replace(original,
                        "    :try_start_0\n    iget-object v0, p0, "
                        "Landroid/net/wifi/OplusWifiManager;->mService:"
                        "Landroid/net/wifi/IOplusWifiManager;\n\n"
                        "    if-eqz v0, :cond_wifi_relookup\n\n"
                        f"    instance-of v0, v0, {default}\n\n"
                        "    if-eqz v0, :cond_16\n\n"
                        "    :cond_wifi_relookup\n")
    store = ("    iput-object v0, p0, Landroid/net/wifi/OplusWifiManager;->mService:"
             "Landroid/net/wifi/IOplusWifiManager;\n")
    if body.count(store) != 1:
        raise ValueError("Unexpected notifyBatteryInfoChanged service store")
    body = body.replace(store,
                        "    if-eqz v0, :cond_wifi_battery\n\n" + store +
                        "\n    :cond_wifi_battery\n")
    manager.write_text(source[:start] + body + source[end:])


def patch_shoulder_support(second):
    path = second / "com/oplus/shoulderpressure/OplusShoulderPressureManager.smali"
    source = path.read_text()
    probe = "    invoke-interface {v0, p1, p2}, Lcom/oplus/shoulderpressure/IOplusShoulderPressureManager;->isShoulderPressureNodeSupport(II)Z"
    if source.count(probe) != 1:
        raise ValueError("Review shoulder pressure support probe")
    guard = "    if-nez v0, :query_pressure\n\n    const/4 v0, 0x0\n\n    return v0\n\n    :query_pressure\n"
    path.write_text(source.replace(probe, guard + probe))


def patch_default_arrays(first, second):
    pattern = re.compile(
        r"(^\.method [^\n]*\)(\[+(?:L[A-Za-z0-9/$]+;|[ZBCSIFJD]))\n"
        r"(?:(?!^\.end method).)*?^    )const/4 (v\d+), 0x0\n(\n    return-object \3$)",
        re.M | re.S)
    total = 0
    for root in (first, second):
        for path in root.rglob("*.smali"):
            if not path.name.endswith("$Default.smali"):
                continue
            source = path.read_text()

            def replace(match):
                return (match[1] + f"const/4 {match[3]}, 0x0\n\n"
                        f"    new-array {match[3]}, {match[3]}, {match[2]}"
                        + match[4])

            source, replaced = pattern.subn(replace, source)
            if replaced:
                total += replaced
                path.write_text(source)
    if total != 50:
        raise ValueError(f"Review the default array entry points for this donor: {total}")


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("first", type=Path, help="Unmodified baksmali tree of oplus-framework.jar")
    parser.add_argument("second", type=Path, help="Unmodified baksmali tree of oplus-framework2.jar")
    parser.add_argument("--native-only", action="store_true", help="Start from the v17 boot jars")
    args = parser.parse_args()
    if not args.native_only:
        add_communication_interfaces(args.first, args.second)
        patch_animators(args.first, args.second)
    patch_native_loads(args.first, args.second)
    patch_default_collections(args.first, args.second)
    patch_wifi_service_fallback(args.first, args.second)
    patch_default_arrays(args.first, args.second)
    patch_shoulder_support(args.second)
