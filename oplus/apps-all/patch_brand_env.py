import re
import sys
from pathlib import Path

path = Path(sys.argv[1]) / "com/heytap/msp/sdk/brand/a/a.smali"
source = path.read_text()
pattern = re.compile(r"\.method public static (\w+)\(\)Z\n.*?\n\.end method\n", re.S)
matches = [m for m in pattern.finditer(source) if "67843bc0e7e7b09cc369beabf05e9d30" in m.group(0)]
if len(matches) != 1:
    raise ValueError("brand check")
match = matches[0]
replacement = f".method public static {match.group(1)}()Z\n    .registers 1\n\n    const/4 v0, 0x1\n\n    return v0\n.end method\n"
path.write_text(source[:match.start()] + replacement + source[match.end():])
