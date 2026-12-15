import sys
from pathlib import Path

path = Path(sys.argv[1]) / "com/android/server/telecom/TelecomServiceImpl$1.smali"
source = path.read_text()
old = "Lcom/android/modules/utils/ParceledListSlice;"
new = "Lcom/android/internal/telecom/jarjar/com/android/modules/utils/ParceledListSlice;"
methods = [
    ("getAllPhoneAccountHandles", ""),
    ("getAllPhoneAccounts", ""),
    ("getCallCapablePhoneAccounts", "ZLjava/lang/String;Ljava/lang/String;Z"),
    ("getOwnSelfManagedPhoneAccounts", "Ljava/lang/String;Ljava/lang/String;"),
    ("getPhoneAccountsForPackage", "Ljava/lang/String;"),
    ("getPhoneAccountsSupportingScheme", "Ljava/lang/String;Ljava/lang/String;"),
    ("getRegisteredPhoneAccounts", "Ljava/lang/String;Ljava/lang/String;"),
    ("getSelfManagedPhoneAccounts", "Ljava/lang/String;Ljava/lang/String;"),
]
for name, params in methods:
    if source.count(f".method public final {name}({params}){old}") != 1:
        raise ValueError(name)
    if f"{name}({params}){new}" in source:
        raise ValueError(name)
blocks = []
for name, params in methods:
    args = params.count(";") + params.count("Z")
    registers = args + 3
    invoke = ", ".join(f"p{index}" for index in range(args + 1))
    blocks.append(f"""
.method public final {name}({params}){new}
    .registers {registers}

    invoke-virtual {{{invoke}}}, Lcom/android/server/telecom/TelecomServiceImpl$1;->{name}({params}){old}

    move-result-object v0

    if-nez v0, :cond_wrap

    const/4 v0, 0x0

    return-object v0

    :cond_wrap
    invoke-virtual {{v0}}, {old}->getList()Ljava/util/List;

    move-result-object v0

    new-instance v1, {new}

    invoke-direct {{v1, v0}}, {new}-><init>(Ljava/util/List;)V

    return-object v1
.end method
""")
path.write_text(source.rstrip() + "\n" + "".join(blocks))
