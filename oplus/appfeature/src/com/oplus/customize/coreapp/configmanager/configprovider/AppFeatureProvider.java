package com.oplus.customize.coreapp.configmanager.configprovider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class AppFeatureProvider extends ContentProvider {
    private static final String[] COLUMNS = {"_id", "featurename", "parameters", "lists"};
    private static final Pattern QUOTED = Pattern.compile("'([^']+)'");
    private static final Map<String, String> FEATURES = new HashMap<>();

    static {
        FEATURES.put("athena.kill.adjust.priority.accord.memory", "boolean:true");
        FEATURES.put("athena.kill.power.adaptive.mode.clean", "boolean:true");
        FEATURES.put("athena.kill.proactive_clean", "boolean:true");
        FEATURES.put("athena.kill.support_tap_renew", "boolean:true");
        FEATURES.put("com.android.launcher.DISABLE_OTA_ADD_BREENO_US_CARD", "boolean:true");
        FEATURES.put("com.android.launcher.INDICATOR_BREENO_ENTRY_ENABLE", "boolean:true");
        FEATURES.put("com.android.launcher.grid_layout_x_y", "String:4|6");
        FEATURES.put("com.android.launcher.recent_lock_limit_num", "String:8|10-16|15-24|20");
        FEATURES.put("com.android.incallui.region_cn", "boolean:false");
        FEATURES.put("com.android.settings.cn_version", "boolean:true");
        FEATURES.put("com.android.settings.disable_multi_user_low_mem", "boolean:true");
        FEATURES.put("com.android.settings.otg_entry.disable", "boolean:true");
        FEATURES.put("com.android.systemui.prevent_mode_default_off", "boolean:true");
        FEATURES.put("com.coloros.sceneservice.public_transport_amap_enable", "int:1");
        FEATURES.put("com.coloros.sceneservice.public_transport_baidu_enable", "int:1");
        FEATURES.put("com.oplus.aimemory.mind_map_enable", "boolean:true");
        FEATURES.put("com.oplus.appcompat.texture_effect.Enable", "boolean:true");
        FEATURES.put("com.oplus.battery.autostart_limit_num", "String:8|10-16|15-24|20");
        FEATURES.put("com.oplus.battery.power_save_mode_tile", "boolean:true");
        FEATURES.put("com.oplus.blur", "boolean:true");
        FEATURES.put("com.oplus.blur.support_upgrade_anim_material_blur", "boolean:true");
        FEATURES.put("com.oplus.calculator.use_system_alpha_adjust", "boolean:true");
        FEATURES.put("com.oplus.cast.COUI_OS15", "boolean:true");
        FEATURES.put("com.oplus.cast.notification_uniformization", "boolean:true");
        FEATURES.put("com.oplus.cast.oplus_projection_2.0", "boolean:true");
        FEATURES.put("com.oplus.cast.virtualDisplay_uniformization", "boolean:true");
        FEATURES.put("com.oplus.deepthinker.startup.defer.time", "long:600000");
        FEATURES.put("com.oplus.dfs.3rd_crossdevice_filemanager", "int:11");
        FEATURES.put("com.oplus.dsf.groupkey", "boolean:false");
        FEATURES.put("com.oplus.faceunlock", "boolean:true");
        FEATURES.put("com.oplus.feature.hq_doc_scan_enable", "boolean:true");
        FEATURES.put("com.oplus.icons.icon_config", "String:{\"smooth_corner\": 30, \"smooth_corner_g2\": 53.57143, \"smooth_weight\": 0.99,\"smooth_weight_g2\": 3.0, \"min_corner\": 30}");
        FEATURES.put("com.oplus.interconnect.aw.support", "int:1");
        FEATURES.put("com.oplus.launcher.support_dynamic_blur", "boolean:true");
        FEATURES.put("com.oplus.linker.ability_level", "int:0");
        FEATURES.put("com.oplus.linker.sceneawarness.support", "boolean:true");
        FEATURES.put("com.oplus.livealert.capsule", "boolean:true");
        FEATURES.put("com.oplus.matrix.auto_execute_enable", "int:1");
        FEATURES.put("com.oplus.mediaturbo.tencent_meeting", "boolean:true");
        FEATURES.put("com.oplus.mediaturbo.tencent_video_enduring", "boolean:true");
        FEATURES.put("com.oplus.mediaturbo.video_enduring_2.0", "boolean:true");
        FEATURES.put("com.oplus.midas_ostats.restriction", "String:ramGb=6|version=all");
        FEATURES.put("com.oplus.note.enable_doc_thumb", "boolean:true");
        FEATURES.put("com.oplus.notificationmanager.fluidseedingsettings", "boolean:true");
        FEATURES.put("com.oplus.oassist.light_os_level", "int:0");
        FEATURES.put("com.oplus.ocar.carfusion.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.carfusion.miniwidow.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.carfusion.miniwindow.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.drivemode.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.improved.design.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.ubiquitous", "boolean:true");
        FEATURES.put("com.oplus.ocar.voicefusion.enable", "boolean:true");
        FEATURES.put("com.oplus.ocar.voipcall.enable", "boolean:true");
        FEATURES.put("com.oplus.ota.brand", "String:oneplus");
        FEATURES.put("com.oplus.ota.compability_support", "boolean:true");
        FEATURES.put("com.oplus.ota.feedback_activity_region_mark", "String:CN");
        FEATURES.put("com.oplus.ota.install_check_support", "boolean:true");
        FEATURES.put("com.oplus.ota.print_log", "boolean:true");
        FEATURES.put("com.oplus.ota.questionnaire_support", "boolean:true");
        FEATURES.put("com.oplus.ota.show_appointment_entry", "boolean:true");
        FEATURES.put("com.oplus.pantanal.ums.group_card_uninstall", "boolean:true");
        FEATURES.put("com.oplus.phonemanager.ai_call_anti_fraud", "int:1");
        FEATURES.put("com.oplus.phonemanager.ai_deepfake_detect", "boolean:true");
        FEATURES.put("com.oplus.phonemanager.ai_voice_detect", "int:1");
        FEATURES.put("com.oplus.ridermode.light_os", "int:0");
        FEATURES.put("com.oplus.romupdate.is_exp", "boolean:false");
        FEATURES.put("com.oplus.romupdate.is_log_print_limit", "boolean:true");
        FEATURES.put("com.oplus.screenrecorder.area_record", "boolean:true");
        FEATURES.put("com.oplus.securitypermission.appwidget_enable", "boolean:true");
        FEATURES.put("com.oplus.securitypermission.recommend_ignored_enable", "boolean:true");
        FEATURES.put("com.oplus.securitypermission.upload_app_intercept", "boolean:true");
        FEATURES.put("com.oplus.seedling.support_entrance_control", "boolean:true");
        FEATURES.put("com.oplus.settings.feature.face", "boolean:true");
        FEATURES.put("com.oplus.software.support.mini_capsule", "boolean:true");
        FEATURES.put("com.oplus.support_ai_seedling", "boolean:true");
        FEATURES.put("com.oplus.systemui.enable_lightfeature_notificationshade", "boolean:true");
        FEATURES.put("com.oplus.systemui.fluid_seeding_settings_for_ex", "boolean:true");
        FEATURES.put("com.oplus.systemui.livealert_effect_light.enable", "boolean:true");
        FEATURES.put("com.oplus.systemui.media.seedling.livealert", "boolean:true");
        FEATURES.put("com.oplus.systemui.media_immersive_fullscreen", "boolean:true");
        FEATURES.put("com.oplus.systemui.seedling.livealert", "boolean:true");
        FEATURES.put("com.oplus.travelengine.shake.enable", "int:1");
        FEATURES.put("com.oplus.virtual_device.fuyao_remote_camera", "int:1");
        FEATURES.put("com.oplus.wallpapers.ai_camera_movement", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.ai_copywriter", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.ai_smart_layout", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.home_page_reflection_effect", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.keyguard_style_switch", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.livephoto_wallpaper", "boolean:true");
        FEATURES.put("com.oplus.wallpapers.os_version_type", "String:FULL_WEIGHT");
        FEATURES.put("com.oplus.wallpapers.weather_mountain_wallpaper", "boolean:true");
        FEATURES.put("com.oplusos.deepthinker.cn.enable", "boolean:true");
        FEATURES.put("com.oplusos.deepthinker.datacloud.enable", "boolean:true");
        FEATURES.put("com.oplusos.sau.downloadByDialog", "boolean:false");
        FEATURES.put("com.oplusos.sau.forbidSilent", "boolean:false");
        FEATURES.put("com.oplusos.sau.popUpDialog", "boolean:false");
        FEATURES.put("com.oplusos.sau.print_log", "boolean:true");
        FEATURES.put("com.oplusos.sau.showToast", "boolean:false");
        FEATURES.put("com.opus.systemui.disable_qs_list", "String:weixinpay,osie,lris");
        FEATURES.put("com_oplus_soundrecord_aigc_settings", "int:0");
        FEATURES.put("oplus.animation.round.support", "boolean:true");
        FEATURES.put("oplus.feature.custom.material.color", "boolean:true");
        FEATURES.put("oplus.osense.appswitch.delay_time", "String:2000");
        FEATURES.put("oplus.software.adaptive_smooth_animation", "boolean:true");
        FEATURES.put("oplus.software.alwaysalive.enable", "boolean:true");
        FEATURES.put("oplus.software.alwaysalive.splash_opt.enable", "boolean:true");
        FEATURES.put("oplus.software.light_os_smooth_anim", "boolean:true");
        FEATURES.put("oplus.software.splice.navigation_gesture", "boolean:true");
        FEATURES.put("oplus.software.lockscreen.enable.standard_refresh_rate", "boolean:true");
        FEATURES.put("oplus.software.systemui.navbar_pick_color", "boolean:true");
        FEATURES.put("oplus.software.fake_insets", "boolean:true");
        FEATURES.put("oplus.software.display.aod_ramless_support", "boolean:true");
        FEATURES.put("oplus.software.aon_enable", "boolean:true");
        FEATURES.put("oplus.software.aon_aod_enable", "boolean:true");
        FEATURES.put("oplus.hardware.aon_enable", "boolean:true");
        FEATURES.put("oplus.software.unlock.animation_exit_fast", "boolean:true");
        FEATURES.put("os.carlink.caralert", "boolean:true");
        FEATURES.put("os.carlink.carcontrol", "boolean:true");
        FEATURES.put("os.charge.settings.wirelesscharge.support", "boolean:true");
        FEATURES.put("os.carlink.carkey", "boolean:true");
        FEATURES.put("os.carlink.ccc.key_sharing", "boolean:true");
        FEATURES.put("os.carlink.ccc.rke", "boolean:true");
        FEATURES.put("os.carlink.ocar.xgui", "boolean:true");
        FEATURES.put("os.graphic.gallery.photoeditor.aibesttake", "int:1");
        FEATURES.put("os.tool.onetrace.performance.ood", "boolean:true");
        FEATURES.put("os.tool.onetrace.performance.ottrace", "boolean:true");
        FEATURES.put("os.tool.onetrace.performance.ottrace.consumer.type", "String:RING_BUFFER");
        FEATURES.put("os.tool.onetrace.thermal.detect", "boolean:true");
        FEATURES.put("os.tool.onetrace.thermal.metric", "boolean:true");
        FEATURES.put("os.tool.onetrace.thermal.ostats", "boolean:true");
    }

    @Override
    public boolean onCreate() {
        return true;
    }

    private static Set<String> requested(String selection, String[] selectionArgs) {
        Set<String> result = new LinkedHashSet<>();
        if (selectionArgs != null) {
            for (String feature : selectionArgs) {
                if (feature != null) {
                    result.add(feature);
                }
            }
        }
        if (selection != null) {
            Matcher matcher = QUOTED.matcher(selection);
            while (matcher.find()) {
                result.add(matcher.group(1));
            }
        }
        if (result.isEmpty()) {
            result.addAll(FEATURES.keySet());
        }
        return result;
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs,
            String sortOrder) {
        String[] columns = projection == null || projection.length == 0 ? COLUMNS : projection;
        MatrixCursor cursor = new MatrixCursor(columns);
        int id = 1;
        for (String feature : requested(selection, selectionArgs)) {
            String parameters = FEATURES.get(feature);
            if (parameters == null) {
                continue;
            }
            MatrixCursor.RowBuilder row = cursor.newRow();
            for (String column : columns) {
                switch (column) {
                    case "_id":
                        row.add(id);
                        break;
                    case "featurename":
                        row.add(feature);
                        break;
                    case "parameters":
                        row.add(parameters);
                        break;
                    case "lists":
                        row.add("");
                        break;
                    default:
                        row.add(null);
                }
            }
            id++;
        }
        return cursor;
    }

    @Override
    public String getType(Uri uri) {
        return "vnd.android.cursor.dir/vnd.oplus.appfeature";
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        return new Bundle();
    }
}
