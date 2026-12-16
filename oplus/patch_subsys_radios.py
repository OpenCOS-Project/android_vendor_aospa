import sys
from pathlib import Path

path = Path(sys.argv[1]) / "com/oplus/subsys/SubsystemComponentFactory.smali"
source = path.read_text()
old = """    aput-object v2, v0, v1

    .line 166
"""
new = """    aput-object v2, v0, v1

    :try_start_make_service
    invoke-virtual {v2}, Lcom/oplus/radio/RadioService;->makeService()V
    :try_end_make_service
    .catch Ljava/lang/Throwable; {:try_start_make_service .. :try_end_make_service} :catch_make_service

    goto :goto_make_service

    :catch_make_service
    move-exception v2

    :goto_make_service
    .line 166
"""
if source.count(old) != 1:
    raise ValueError("makeRadios")
path.write_text(source.replace(old, new))
