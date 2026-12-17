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

    :try_start_v31_0
    const-string p0, "ALTER TABLE raw_contacts ADD COLUMN spells TEXT;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_0 .. :try_end_v31_0} :catch_v31_0

    goto :goto_v31_0

    :catch_v31_0
    move-exception p0

    :goto_v31_0

    :try_start_v31_1
    const-string p0, "ALTER TABLE raw_contacts ADD COLUMN indicate_phone_or_sim_contact INTEGER NOT NULL DEFAULT -1;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_1 .. :try_end_v31_1} :catch_v31_1

    goto :goto_v31_1

    :catch_v31_1
    move-exception p0

    :goto_v31_1

    :try_start_v31_2
    const-string p0, "ALTER TABLE raw_contacts ADD COLUMN is_restricted INTEGER DEFAULT 0;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_2 .. :try_end_v31_2} :catch_v31_2

    goto :goto_v31_2

    :catch_v31_2
    move-exception p0

    :goto_v31_2

    :try_start_v31_3
    const-string p0, "ALTER TABLE raw_contacts ADD COLUMN modify_date INTEGER NOT NULL DEFAULT 0;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_3
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_3 .. :try_end_v31_3} :catch_v31_3

    goto :goto_v31_3

    :catch_v31_3
    move-exception p0

    :goto_v31_3

    :try_start_v31_4
    const-string p0, "ALTER TABLE raw_contacts ADD COLUMN insert_app TEXT;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_4 .. :try_end_v31_4} :catch_v31_4

    goto :goto_v31_4

    :catch_v31_4
    move-exception p0

    :goto_v31_4

    :try_start_v31_5
    const-string p0, "ALTER TABLE contacts ADD COLUMN starred_move_flag INTEGER DEFAULT 0;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_5
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_5 .. :try_end_v31_5} :catch_v31_5

    goto :goto_v31_5

    :catch_v31_5
    move-exception p0

    :goto_v31_5

    :try_start_v31_6
    const-string p0, "ALTER TABLE data ADD COLUMN sim_id INTEGER NOT NULL DEFAULT -1;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_6
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_6 .. :try_end_v31_6} :catch_v31_6

    goto :goto_v31_6

    :catch_v31_6
    move-exception p0

    :goto_v31_6

    :try_start_v31_7
    const-string p0, "ALTER TABLE groups ADD COLUMN group_ring TEXT;"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_7
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_7 .. :try_end_v31_7} :catch_v31_7

    goto :goto_v31_7

    :catch_v31_7
    move-exception p0

    :goto_v31_7

    :try_start_v31_8
    const-string p0, "CREATE TABLE IF NOT EXISTS poster_photo (_id INTEGER PRIMARY KEY AUTOINCREMENT,image_file TEXT,cutout_file TEXT,photo_rect TEXT,backdrop_rect TEXT,square_backdrop_rect TEXT,image_sync1 TEXT,image_sync2 TEXT,image_sync3 TEXT,image_sync4 TEXT,image_sync5 TEXT,image_md5 TEXT,cutout_sync1 TEXT,cutout_sync2 TEXT,cutout_sync3 TEXT,cutout_sync4 TEXT,cutout_sync5 TEXT,cutout_md5 TEXT,display_name TEXT,depth_effect INTEGER DEFAULT 0,square_depth_effect INTEGER DEFAULT 0,name_high_ratio FLOAT,square_name_high_ratio FLOAT,dirty INTEGER DEFAULT 0,deleted INTEGER DEFAULT 0,source_id TEXT,version INTEGER DEFAULT 1,data1 TEXT,data2 TEXT,data3 TEXT,data4 TEXT,data5 TEXT,data6 TEXT,data7 TEXT,data8 TEXT);"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_8
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_8 .. :try_end_v31_8} :catch_v31_8

    goto :goto_v31_8

    :catch_v31_8
    move-exception p0

    :goto_v31_8

    :try_start_v31_9
    const-string p0, "CREATE TABLE IF NOT EXISTS pinyin_search (contact_id INTEGER REFERENCES contacts(_id) NOT NULL,raw_contact_id INTEGER REFERENCES raw_contacts(_id) NOT NULL, pinyin TEXT, spell_index TEXT,hanzi_index TEXT,digitals TEXT,nt_nine TEXT);"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_9
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_9 .. :try_end_v31_9} :catch_v31_9

    goto :goto_v31_9

    :catch_v31_9
    move-exception p0

    :goto_v31_9

    :try_start_v31_10
    const-string p0, "CREATE TABLE IF NOT EXISTS special_pinyin_search ( _id INTEGER NOT NULL,pinyin TEXT, spell_index TEXT,hanzi_index TEXT,digitals TEXT,phonebook_bucket INTEGER NOT NULL DEFAULT 0 ,nt_nine TEXT);"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_10
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_10 .. :try_end_v31_10} :catch_v31_10

    goto :goto_v31_10

    :catch_v31_10
    move-exception p0

    :goto_v31_10

    :try_start_v31_11
    const-string p0, "CREATE TABLE IF NOT EXISTS special_contacts (_id INTEGER PRIMARY KEY AUTOINCREMENT,number TEXT,en_name TEXT,cn_name TEXT,tw_name TEXT,photo_data blob not null,searchable TEXT);"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_11
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_11 .. :try_end_v31_11} :catch_v31_11

    goto :goto_v31_11

    :catch_v31_11
    move-exception p0

    :goto_v31_11

    :try_start_v31_12
    const-string p0, "CREATE TABLE IF NOT EXISTS affiliated_calls (_id INTEGER PRIMARY KEY AUTOINCREMENT,date INTEGER NOT NULL DEFAULT 0,times_contacted INTEGER NOT NULL DEFAULT 0,raw_contact_id INTEGER NOT NULL DEFAULT 0,UNIQUE(date,raw_contact_id ));"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_12
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_12 .. :try_end_v31_12} :catch_v31_12

    goto :goto_v31_12

    :catch_v31_12
    move-exception p0

    :goto_v31_12

    :try_start_v31_13
    const-string p0, "CREATE TABLE IF NOT EXISTS times_contacted_table (contact_id INTEGER NOT NULL DEFAULT 0 REFERENCES contacts(_id) ,times_contacted INTEGER NOT NULL DEFAULT 0,UNIQUE(contact_id));"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v31_13
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v31_13 .. :try_end_v31_13} :catch_v31_13

    goto :goto_v31_13

    :catch_v31_13
    move-exception p0

    :goto_v31_13
"""
if source.count(old) != 1:
    raise ValueError(path)
path.write_text(source.replace(old, new))

old2 = """.method private createRawContactStarredTrigger(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 3
"""
new2 = """.method private createRawContactStarredTrigger(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 3

    const-string p0, "CREATE TABLE IF NOT EXISTS favorites_contacts (favorites_id INTEGER PRIMARY KEY AUTOINCREMENT,data_id INTEGER,favorites_position INTEGER DEFAULT 0);"

    invoke-virtual {p1, p0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
"""
source = path.read_text()
if source.count(old2) != 1:
    raise ValueError(path)
path.write_text(source.replace(old2, new2))

old3 = """.method public onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 4
"""
new3 = """.method public onOpen(Landroid/database/sqlite/SQLiteDatabase;)V
    .registers 4

    :try_start_v36_customize_search
    const-string v0, "CREATE VIRTUAL TABLE IF NOT EXISTS customize_search USING FTS4 ( _id UNIQUE INTEGER REFERENCES data(_id) NOT NULL, contact_id INTEGER REFERENCES contacts(_id) NOT NULL, display_name TEXT, sort_key TEXT, times_contacted INTEGER NOT NULL DEFAULT 0, photo_id TEXT, lookup TEXT, phone_number TEXT, phone_type TEXT, phone_type_custom TEXT, pinyin TEXT, spell_index TEXT, hanzi_index TEXT, digitals TEXT, data9 INTEGER NOT NULL DEFAULT 1.5, the_order INTEGER NOT NULL DEFAULT 0, nt_nine TEXT, phonebook_bucket INTEGER NOT NULL DEFAULT 27, countryiso TEXT )"

    invoke-virtual {p1, v0}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;)V
    :try_end_v36_customize_search
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_v36_customize_search .. :try_end_v36_customize_search} :catch_v36_customize_search

    goto :goto_v36_customize_search

    :catch_v36_customize_search
    move-exception v0

    :goto_v36_customize_search
"""
source = path.read_text()
if source.count(old3) != 1:
    raise ValueError(path)
path.write_text(source.replace(old3, new3))
