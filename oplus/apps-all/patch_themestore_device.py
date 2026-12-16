import re
import sys
from pathlib import Path

path = Path(sys.argv[1]) / "br/a.smali"
source = path.read_text()
pattern = re.compile(r"\.method private static b\(\)Z\n.*?\n\.end method\n", re.S)
matches = [m for m in pattern.finditer(source) if "DeviceChecker" in m.group(0)]
if len(matches) != 1:
    raise ValueError("device checker")
match = matches[0]
replacement = ".method private static b()Z\n    .registers 1\n\n    const/4 v0, 0x1\n\n    return v0\n.end method\n"
path.write_text(source[:match.start()] + replacement + source[match.end():])
