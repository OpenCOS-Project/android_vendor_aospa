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


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("first", type=Path, help="Unmodified baksmali tree of oplus-framework.jar")
    parser.add_argument("second", type=Path, help="Unmodified baksmali tree of oplus-framework2.jar")
    args = parser.parse_args()
    add_communication_interfaces(args.first, args.second)
    patch_animators(args.first, args.second)
