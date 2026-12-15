import sys
from pathlib import Path

path = Path(sys.argv[1]) / "com/android/providers/contacts/ContactsDatabaseHelper.smali"
source = path.read_text()
old = """.method private createContactsTriggersForStarredPosition(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 2
"""
new = """.method private createContactsTriggersForStarredPosition(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 2

    :try_start_acore
    const-string p0, "ALTER TABLE contacts ADD COLUMN starred_position INTEGER NOT NULL DEFAULT 0;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_acore
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_acore .. :try_end_acore} :catch_acore

    goto :goto_acore

    :catch_acore
    move-exception p0

    :goto_acore
"""
if source.count(old) != 1:
    raise ValueError(path)
path.write_text(source.replace(old, new))
