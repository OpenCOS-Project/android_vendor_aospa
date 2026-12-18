import sys
from pathlib import Path

root = Path(sys.argv[1])

path = root / "r7/v.smali"
source = path.read_text()
old = """.method public static final c(Landroid/content/Context;)Z
    .registers 5
"""
new = """.method public static final c(Landroid/content/Context;)Z
    .registers 5
    const/4 p0, 0x1
    return p0
"""
if source.count(old) != 1:
    raise ValueError("cddNotShow")
path.write_text(source.replace(old, new))

path = root / "s7/d.smali"
source = path.read_text()
olds = [
    """    :goto_32
    if-eqz v2, :cond_3a

    .line 52
    .line 53
    if-eqz v1, :cond_3a

    .line 54
    .line 55
""",
    """    :goto_32
    if-eqz v2, :cond_3a

    if-eqz v1, :cond_3a

""",
]
for old in olds:
    if source.count(old) == 1:
        path.write_text(source.replace(old, "    :goto_32\n"))
        break
else:
    raise ValueError("privacy")

path = root / "com/oplus/screenrecorder/common/h.smali"
source = path.read_text()
for name, regs in [("a", 3), ("b", 2), ("c", 2), ("d", 3)]:
    old = f".method public final {name}(Ljava/lang/String;)V\n    .registers {regs}\n"
    new = f".method public final {name}(Ljava/lang/String;)V\n    .registers {max(regs, 3)}\n"
    new += "    const-string v0, \"OpenColorRecorder\"\n"
    new += "    invoke-static {v0, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I\n"
    if source.count(old) != 1:
        raise ValueError("log" + name)
    source = source.replace(old, new)
path.write_text(source)
