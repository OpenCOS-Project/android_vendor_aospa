import sys
from pathlib import Path

path = Path(sys.argv[1]) / "com/coloros/direct/setting/util/CommonUtils.smali"
source = path.read_text()
old = """    const-string v1, "getTopPackage failed:appIfs = null"

    invoke-static {v0, v1}, Lxn0;->c(Ljava/lang/String;Ljava/lang/String;)V

    return-object v2
"""
new = """    const-string v1, "getTopPackage failed:appIfs = null"

    invoke-static {v0, v1}, Lxn0;->c(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    return-object v1
"""
if source.count(old) != 1:
    raise ValueError("getTopPackages")
path.write_text(source.replace(old, new))
