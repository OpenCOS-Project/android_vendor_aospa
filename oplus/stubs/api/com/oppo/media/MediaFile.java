package com.oppo.media;

import android.webkit.MimeTypeMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class MediaFile {
    private static final String APK = "application/vnd.android.package-archive";
    private static final Map<String, MediaFileType> TYPES = new HashMap<>();

    public static final class MediaFileType {
        public final int fileType;
        public final String mimeType;

        public MediaFileType(int fileType, String mimeType) {
            this.fileType = fileType;
            this.mimeType = mimeType;
        }
    }

    private static void register(int type, String mime, String... extensions) {
        MediaFileType entry = new MediaFileType(type, mime);
        for (String extension : extensions) TYPES.put(extension, entry);
    }

    static {
        register(1, "audio/mpeg", "mp3", "mpga");
        register(2, "audio/mp4", "m4a", "m4b");
        register(3, "audio/x-wav", "wav", "wave");
        register(4, "audio/amr", "amr");
        register(5, "audio/amr-wb", "awb");
        register(6, "audio/x-ms-wma", "wma");
        register(7, "audio/ogg", "ogg", "oga");
        register(7, "audio/opus", "opus");
        register(8, "audio/aac", "aac", "adts");
        register(9, "audio/x-matroska", "mka");
        register(10, "audio/flac", "flac");
        register(11, "audio/midi", "mid", "midi", "xmf", "mxmf", "rtttl", "rtx", "ota");
        register(12, "audio/sp-midi", "smf");
        register(13, "audio/imelody", "imy");
        register(1001, "audio/ape", "ape");
        register(1002, "audio/mpeg", "mp2");
        register(1003, "audio/cue", "cue");
        register(21, "video/mp4", "mp4");
        register(22, "video/x-m4v", "m4v");
        register(23, "video/3gpp", "3gp", "3gpp");
        register(24, "video/3gpp2", "3g2", "3gpp2");
        register(25, "video/x-ms-wmv", "wmv");
        register(26, "video/x-ms-asf", "asf");
        register(27, "video/x-matroska", "mkv");
        register(28, "video/mp2t", "ts", "mts");
        register(29, "video/x-msvideo", "avi");
        register(30, "video/webm", "webm");
        register(200, "video/mpeg", "mpg", "mpeg");
        register(1101, "video/x-flv", "flv", "f4v");
        register(1103, "video/quicktime", "mov", "qt");
        register(1104, "video/mp2t", "m2ts");
        register(31, "image/jpeg", "jpg", "jpeg", "jpe");
        register(32, "image/gif", "gif");
        register(33, "image/png", "png");
        register(34, "image/bmp", "bmp");
        register(35, "image/vnd.wap.wbmp", "wbmp");
        register(36, "image/webp", "webp");
        register(37, "image/heif", "heif", "heic");
        register(37, "image/avif", "avif");
        register(300, "image/x-adobe-dng", "dng");
        register(301, "image/x-canon-cr2", "cr2");
        register(302, "image/x-nikon-nef", "nef");
        register(303, "image/x-nikon-nrw", "nrw");
        register(304, "image/x-sony-arw", "arw");
        register(305, "image/x-panasonic-rw2", "rw2");
        register(306, "image/x-olympus-orf", "orf");
        register(307, "image/x-fuji-raf", "raf");
        register(308, "image/x-pentax-pef", "pef");
        register(309, "image/x-samsung-srw", "srw");
        register(41, "audio/x-mpegurl", "m3u");
        register(42, "audio/x-scpls", "pls");
        register(43, "application/vnd.ms-wpl", "wpl");
        register(44, "application/vnd.apple.mpegurl", "m3u8");
        register(51, "application/x-android-drm-fl", "fl");
        register(100, "text/plain", "txt", "log");
        register(101, "text/html", "htm", "html");
        register(102, "application/pdf", "pdf");
        register(104, "application/msword", "doc");
        register(105, "application/vnd.ms-excel", "xls");
        register(106, "application/vnd.ms-powerpoint", "ppt");
        String office = "application/vnd.openxmlformats-officedocument.";
        register(104, office + "wordprocessingml.document", "docx");
        register(105, office + "spreadsheetml.sheet", "xlsx");
        register(106, office + "presentationml.presentation", "pptx");
        register(107, "application/zip", "zip");
        register(10001, "application/vnd.rar", "rar");
        register(10002, "application/java-archive", "jar");
        register(10011, APK, "apk");
        register(10021, "application/vnd.ms-htmlhelp", "chm");
        register(10022, "text/csv", "csv");
        register(10023, "text/calendar", "ics");
        register(10024, "text/vcard", "vcf");
        register(10025, "text/x-vcalendar", "vcs");
        register(10026, "application/x-expandedbook", "ebk2", "ebk3");
        register(10027, "application/epub+zip", "epub");
    }

    public static MediaFileType getFileType(String path) {
        if (path == null) return null;
        int end = path.length();
        int query = path.indexOf('?');
        int fragment = path.indexOf('#');
        if (query >= 0) end = query;
        if (fragment >= 0) end = Math.min(end, fragment);
        int dot = path.lastIndexOf('.', end - 1);
        if (dot <= path.lastIndexOf('/', end - 1) || dot + 1 >= end) return null;
        String extension = path.substring(dot + 1, end).toLowerCase(Locale.ROOT);
        MediaFileType known = TYPES.get(extension);
        String mime = MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension);
        if (mime == null || mime.equals("application/octet-stream")) return known;
        if (known != null) {
            if (known.mimeType.equals(mime) || known.fileType == 10011) return known;
            return new MediaFileType(known.fileType, mime);
        }
        int type = 0;
        if (mime.startsWith("image/")) type = 31;
        else if (mime.startsWith("audio/")) type = 1;
        else if (mime.startsWith("video/")) type = 21;
        else if (mime.startsWith("text/")) type = 100;
        else if (isApkMimeType(mime)) type = 10011;
        return new MediaFileType(type, mime);
    }

    public static String getMimeTypeForFile(String path) {
        MediaFileType type = getFileType(path);
        return type == null ? null : type.mimeType;
    }

    public static boolean isApkMimeType(String mime) {
        return APK.equalsIgnoreCase(mime);
    }

    public static boolean isAudioFileType(int type) {
        return (type >= 1 && type <= 13) || (type >= 1001 && type <= 1004);
    }

    public static boolean isVideoFileType(int type) {
        return (type >= 21 && type <= 30) || type == 200 || type == 201
                || (type >= 1101 && type <= 1104);
    }

    public static boolean isImageFileType(int type) {
        return (type >= 31 && type <= 37) || (type >= 300 && type <= 309);
    }

    public static boolean isDocFileType(int type) {
        return (type >= 100 && type <= 106 && type != 103) || (type >= 10021 && type <= 10027);
    }

    public static android.net.Uri getDefaultAlarmUri(android.content.Context arg0) { return null; }

    public static boolean isDrmFileType(int arg0) { return false; }

    public static boolean isImageMimeType(java.lang.String arg0) { return false; }

    public static boolean isApkFileType(int arg0) { return false; }

    public static android.net.Uri getDefaultSmsNotificationUri(android.content.Context arg0) { return null; }

    public static boolean isDocMimeType(java.lang.String arg0) { return false; }

    public static android.net.Uri getDefaultNotificationUri(android.content.Context arg0) { return null; }

    public static boolean isCompressFileType(int arg0) { return false; }

    public static int getFileTypeForMimeType(java.lang.String arg0) { return 0; }

    public static boolean isVideoMimeType(java.lang.String arg0) { return false; }

    public static boolean isRawImageMimeType(java.lang.String arg0) { return false; }

    public static java.lang.String getMimeType(java.lang.String arg0, int arg1) { return ""; }

    public static boolean isAudioMimeType(java.lang.String arg0) { return false; }
}
