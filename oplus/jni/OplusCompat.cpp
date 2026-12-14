#include <jni.h>
#include <utils/LightRefBase.h>

namespace {

jlong newProperty() {
    return reinterpret_cast<jlong>(new android::VirtualLightRefBase());
}

char listenerToken;

void releaseListener(void*) {}

jobject emptyMap(JNIEnv* env) {
    jclass map = env->FindClass("java/util/HashMap");
    if (!map) return nullptr;
    jmethodID ctor = env->GetMethodID(map, "<init>", "()V");
    return ctor ? env->NewObject(map, ctor) : nullptr;
}

jlong linearInterpolator(JNIEnv* env) {
    jclass factory = env->FindClass("android/graphics/animation/NativeInterpolatorFactory");
    if (!factory) return 0;
    jmethodID create = env->GetStaticMethodID(factory, "createLinearInterpolator", "()J");
    return create ? env->CallStaticLongMethod(factory, create) : 0;
}

}

extern "C" {

JNIEXPORT void JNICALL Java_android_graphics_GlobalEffect_nativeSetBlurEffectUpdate(JNIEnv*, jclass, jboolean) {}
JNIEXPORT void JNICALL Java_android_graphics_GlobalEffect_nativeSetEffectParam(JNIEnv*, jclass, jobject) {}

JNIEXPORT void JNICALL Java_android_graphics_OplusBaseRenderNode_nSetForceDarkNodeType(jlong, jint) {}
JNIEXPORT void JNICALL Java_android_graphics_OplusBaseRenderNode_nSetUsageForceDarkAlgorithmType(jlong, jint) {}

JNIEXPORT jlong JNICALL Java_android_graphics_OplusCanvasPaint_nCreate(JNIEnv*, jclass, jlong) { return newProperty(); }
JNIEXPORT void JNICALL Java_android_graphics_OplusCanvasPaint_nSyncFromProperty(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT void JNICALL Java_android_graphics_OplusCanvasPaint_nSyncToProperty(JNIEnv*, jclass, jlong, jlong) {}

JNIEXPORT jlong JNICALL Java_android_graphics_OplusDarkModeThirdPartyFilter_native_1CreateDarkModeThirdPartyFilter(JNIEnv*, jclass, jint, jfloat, jfloat) { return 0; }

JNIEXPORT void JNICALL Java_android_graphics_PaintExtImpl_nSetForceZgFont(JNIEnv*, jclass, jlong, jboolean) {}

JNIEXPORT jfloat JNICALL Java_android_graphics_RenderNodeExtImpl_nGetBackdropAlpha(jlong) { return 1.0f; }
JNIEXPORT jboolean JNICALL Java_android_graphics_RenderNodeExtImpl_nSetBackdropAlpha(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_graphics_RenderNodeExtImpl_nSetBackdropRenderEffectWithMode(jlong, jlong, jint) { return JNI_FALSE; }

JNIEXPORT jint JNICALL Java_android_hardware_camera2_OplusCameraManager_nativeSendToAttachHWBufToBufQEvent(JNIEnv*, jobject, jlong) { return -1; }
JNIEXPORT jint JNICALL Java_android_hardware_camera2_OplusCameraManager_nativeSendToBufQAllocEnableEvent(JNIEnv*, jobject, jlong) { return -1; }
JNIEXPORT jint JNICALL Java_android_hardware_camera2_OplusCameraManager_nativeSendToExchgHWBufBtwBufQEvent(JNIEnv*, jobject, jlong) { return -1; }
JNIEXPORT void JNICALL Java_android_hardware_camera2_OplusCameraManager_nativtSendToProcessHeif(JNIEnv*, jobject, jlong) {}

JNIEXPORT jboolean JNICALL Java_android_os_OPlusSNContentInterface_nativeInitMW(JNIEnv*, jclass, jobject) { return JNI_FALSE; }
JNIEXPORT jint JNICALL Java_android_os_OPlusSNContentInterface_nativeDeInitMW(JNIEnv*, jobject) { return -1; }
JNIEXPORT jint JNICALL Java_android_os_OPlusSNContentInterface_nativeSendUpdateCmd(JNIEnv*, jobject, jstring, jstring, jint, jint) { return -1; }
JNIEXPORT void JNICALL Java_android_os_OPlusSNContentInterface_nativeSetExternalSDPath(JNIEnv*, jobject, jstring) {}
JNIEXPORT void JNICALL Java_android_os_OPlusSNContentInterface_nativeSetWhiteListedUID(JNIEnv*, jobject, jint) {}

JNIEXPORT void JNICALL Java_android_os_OneTraceExtImpl_nativeOneTraceBegin(JNIEnv*, jclass, jlong, jstring) {}
JNIEXPORT void JNICALL Java_android_os_OneTraceExtImpl_nativeOneTraceBeginAsync(JNIEnv*, jclass, jlong, jstring, jint) {}
JNIEXPORT void JNICALL Java_android_os_OneTraceExtImpl_nativeOneTraceEnd(JNIEnv*, jclass, jlong) {}
JNIEXPORT void JNICALL Java_android_os_OneTraceExtImpl_nativeOneTraceEndAsync(JNIEnv*, jclass, jlong, jstring, jint) {}
JNIEXPORT jlong JNICALL Java_android_os_OneTraceExtImpl_nativeOneTraceGetEnabledTags() { return 0; }
JNIEXPORT void JNICALL Java_android_os_OneTraceExtImpl_nativeSetTraceEnabled(JNIEnv*, jclass, jboolean) {}

JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_setTipTextPaintAttr(JNIEnv*, jobject, jint, jint) { return 0; }
JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_getAssertMessageState(JNIEnv*, jobject) { return 0; }
JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_hideAssertMessage(JNIEnv*, jobject) { return 0; }
JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_showAssertMessage(JNIEnv*, jobject, jstring) { return 0; }
JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_showAssertMessagePrio(JNIEnv*, jobject, jstring, jint) { return 0; }
JNIEXPORT jint JNICALL Java_android_os_OplusAssertTip_testAddFunction(JNIEnv*, jobject, jint, jint) { return 0; }

JNIEXPORT jint JNICALL Java_android_os_OplusManager_nativeCleanItem(JNIEnv*, jclass, jint) { return -1; }
JNIEXPORT jstring JNICALL Java_android_os_OplusManager_nativeReadCriticalData(JNIEnv* env, jclass, jint, jint) { return env->NewStringUTF(""); }
JNIEXPORT jstring JNICALL Java_android_os_OplusManager_nativeReadRawPartition(JNIEnv* env, jclass, jint, jint) { return env->NewStringUTF(""); }
JNIEXPORT jint JNICALL Java_android_os_OplusManager_nativeSyncCahceToEmmc(JNIEnv*, jclass) { return -1; }
JNIEXPORT jstring JNICALL Java_android_os_OplusManager_nativeTestFunc(JNIEnv* env, jclass, jint, jint) { return env->NewStringUTF(""); }
JNIEXPORT jint JNICALL Java_android_os_OplusManager_nativeUpdateConfig(JNIEnv*, jclass) { return -1; }
JNIEXPORT jint JNICALL Java_android_os_OplusManager_nativeWriteCriticalData(JNIEnv*, jclass, jint, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_android_os_OplusManager_nativeWriteRawPartition(JNIEnv*, jclass, jint, jstring, jstring, jstring, jstring, jstring, jstring, jstring, jint) { return -1; }

JNIEXPORT void JNICALL Java_android_os_OplusSigProtector_nativeInitExitHandler(JNIEnv*, jclass) {}
JNIEXPORT void JNICALL Java_android_os_OplusSigProtector_nativeInitKillHandler(JNIEnv*, jclass) {}
JNIEXPORT void JNICALL Java_android_os_OplusSigProtector_nativeInitSigProtector(JNIEnv*, jclass) {}
JNIEXPORT void JNICALL Java_android_os_OplusSigProtector_nativeStartSigProtector(JNIEnv*, jclass) {}

JNIEXPORT void JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1anr(JNIEnv*, jclass, jstring, jstring) {}
JNIEXPORT void JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1crash(JNIEnv*, jclass, jstring, jstring) {}
JNIEXPORT void JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1error(JNIEnv*, jclass, jstring, jstring, jstring, jstring, jint) {}
JNIEXPORT void JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1info(JNIEnv*, jclass, jstring, jstring) {}
JNIEXPORT void JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1initialize(JNIEnv*, jclass) {}
JNIEXPORT jboolean JNICALL Java_android_os_OplusTpCompLog_native_1oplusTpCompLog_1isEnableFor(JNIEnv*, jclass, jint) { return JNI_FALSE; }

JNIEXPORT void JNICALL Java_android_os_TheiaNativeHelper_nativeInitSigprotector(JNIEnv*, jclass) {}

JNIEXPORT jlong JNICALL Java_android_view_OSpringInterpolator_nCreateOSpringInterpolator(JNIEnv* env, jclass, jdouble, jdouble, jdouble, jfloat, jfloat) { return linearInterpolator(env); }

JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nAddAnimator(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateAnimator(JNIEnv*, jclass, jint, jfloat) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateOplusClipAnimator(JNIEnv*, jclass, jobject, jobject, jobject) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateOplusClipAnimatorA(JNIEnv*, jclass, jobject, jobject, jfloat) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateOplusClipAnimatorRA(JNIEnv*, jclass, jobject, jfloat, jfloat) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateOplusRenderPropertyAnimator(JNIEnv*, jclass, jint, jfloat, jfloat, jfloat) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateSurfaceAnimator(JNIEnv*, jclass, jlong, jobject) { return newProperty(); }
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nCreateValueAnimator(JNIEnv*, jclass) { return newProperty(); }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nEnd(JNIEnv*, jclass, jlong) {}
JNIEXPORT jlong JNICALL Java_android_view_OplusRenderNodeAnimator_nGetDuration(JNIEnv*, jclass, jlong) { return 0; }
JNIEXPORT jfloat JNICALL Java_android_view_OplusRenderNodeAnimator_nGetFinalPosition(JNIEnv*, jclass, jlong) { return 0.0f; }
JNIEXPORT jfloat JNICALL Java_android_view_OplusRenderNodeAnimator_nGetMaxValue(JNIEnv*, jclass, jlong) { return 0.0f; }
JNIEXPORT jfloat JNICALL Java_android_view_OplusRenderNodeAnimator_nGetMinValue(JNIEnv*, jclass, jlong) { return 0.0f; }
JNIEXPORT jfloat JNICALL Java_android_view_OplusRenderNodeAnimator_nGetMinimumVisibleChange(JNIEnv*, jclass, jlong) { return 0.0f; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nMarkDisplayListDirty(jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nOffsetLeftAndRight(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nOffsetTopAndBottom(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nResetPivot(jlong) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nReverse(JNIEnv*, jclass, jlong) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetAllowRunningAsync(JNIEnv*, jclass, jlong, jboolean) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetAlpha(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetBackdropRenderEffect(jlong, jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetBackgroundRenderEffect(jlong, jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetBottom(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetClipBounds(jlong, jint, jint, jint, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetClipBoundsEmpty(jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetClipToBounds(jlong, jboolean) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetClipToOutline(jlong, jboolean) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetDuration(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetElevation(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetInterpolator(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetLeft(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetLeftTopRightBottom(jlong, jint, jint, jint, jint) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetListener(JNIEnv*, jclass, jlong, jobject) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetMaxValue(JNIEnv*, jclass, jlong, jfloat) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetMinValue(JNIEnv*, jclass, jlong, jfloat) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetMinimumVisibleChange(JNIEnv*, jclass, jlong, jfloat) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetOutlineEmpty(jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetOutlineNone(jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetOutlineRoundRect(jlong, jint, jint, jint, jint, jfloat, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetOutlineSmoothRoundRect(jlong, jint, jint, jint, jint, jfloat, jfloat, jboolean, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetPivotX(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetPivotY(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetPulseByVsync(JNIEnv*, jclass, jlong, jboolean) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetQueue(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRenderEffect(jlong, jlong) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRevealClip(jlong, jboolean, jfloat, jfloat, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRight(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRotation(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRotationX(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetRotationY(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetScaleX(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetScaleY(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetSpotShadowColor(jlong, jint) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetStartDelay(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetStartValue(JNIEnv*, jclass, jlong, jfloat) {}
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nSetStartVelocity(JNIEnv*, jclass, jlong, jfloat) {}
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetTop(jlong, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetTranslationX(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetTranslationY(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_android_view_OplusRenderNodeAnimator_nSetTranslationZ(jlong, jfloat) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_android_view_OplusRenderNodeAnimator_nStart(JNIEnv*, jclass, jlong) {}

JNIEXPORT jlong JNICALL Java_android_view_SurfaceControlSfEventListener_nativeCreate(JNIEnv*, jclass, jobject) { return reinterpret_cast<jlong>(&listenerToken); }
JNIEXPORT jlong JNICALL Java_android_view_SurfaceControlSfEventListener_nativeGetFinalizer(JNIEnv*, jclass) { return reinterpret_cast<jlong>(releaseListener); }
JNIEXPORT void JNICALL Java_android_view_SurfaceControlSfEventListener_nativeRegister(JNIEnv*, jclass, jlong) {}
JNIEXPORT void JNICALL Java_android_view_SurfaceControlSfEventListener_nativeUnregister(JNIEnv*, jclass, jlong) {}

JNIEXPORT jint JNICALL Java_android_view_SurfaceExtImpl_nativeSetMaxDequeuedBufferCount(JNIEnv*, jobject, jlong, jint) { return -1; }

JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeAddDirName(JNIEnv*, jclass, jstring, jlong) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeAddNomediaDirName(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeAddPkgName(JNIEnv*, jclass, jstring, jlong) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeCloseDev(JNIEnv*, jclass) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeDelDirName(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeDelNomediaDirName(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeDelPkgName(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeGetAcmOpstat(JNIEnv*, jclass) { return 0; }
JNIEXPORT jlong JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeGetDirFlag(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jlong JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeGetPkgFlag(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeOpenDev(JNIEnv*, jclass) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeSearchNomediaDir(JNIEnv*, jclass, jstring) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_acmutils_OplusAcmUtils_nativeSetAcmOpstat(JNIEnv*, jclass, jint) { return -1; }

JNIEXPORT jintArray JNICALL Java_com_oplus_afs_OplusAfsManager_nativeAfsConfigSceneConfigGet(JNIEnv* env, jclass, jint) { return env->NewIntArray(0); }

JNIEXPORT void JNICALL Java_com_oplus_closeloop_OplusCloseLoopManager_doThreadNotify(JNIEnv*, jclass, jstring) {}

JNIEXPORT jint JNICALL Java_com_oplus_database_sqlite_OplusSQLiteConnection_nativeRegisterCustomFunction(JNIEnv*, jclass, jstring, jlong, jint, jlong) { return -1; }

JNIEXPORT jobject JNICALL Java_com_oplus_dfr_OParser_nativeAnalysis(JNIEnv* env, jclass, jstring, jstring, jstring) { return emptyMap(env); }

JNIEXPORT jint JNICALL Java_com_oplus_dft_Postman_nativedftPrintlnNative(JNIEnv*, jclass, jint, jint, jstring, jstring) { return 0; }
JNIEXPORT void JNICALL Java_com_oplus_dft_Postman_nativeflushDftHeap(JNIEnv*, jclass, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_dft_Postman_nativefreeDftHeap(JNIEnv*, jclass, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_dft_Postman_nativeinitDftHeap(JNIEnv*, jclass, jint, jlong) {}

JNIEXPORT jint JNICALL Java_com_oplus_dispatch_FdHelper_nativeCreateWakeFd(JNIEnv*, jclass, jint) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_dispatch_FdHelper_nativeEpollCreate(JNIEnv*, jclass) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_dispatch_FdHelper_nativeEpollCtl(JNIEnv*, jclass, jint, jint, jint, jint, jlong) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_dispatch_FdHelper_nativeEpollWait(JNIEnv*, jobject, jint, jint, jint) { return -1; }
JNIEXPORT void JNICALL Java_com_oplus_dispatch_FdHelper_nativeWake(JNIEnv*, jobject, jint) {}

JNIEXPORT void JNICALL Java_com_oplus_graphics_OplusHardwareRenderer_nSetupAltair(JNIEnv*, jclass) {}

JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusAddVideoCovr_nativeAddVideoCovr(JNIEnv*, jclass, jobject, jstring, jint) { return nullptr; }
JNIEXPORT void JNICALL Java_com_oplus_media_OplusAddVideoCovr_nativeInit(JNIEnv*, jclass) {}

JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeCheckPPS(JNIEnv*, jclass, jbyteArray) { return JNI_FALSE; }
JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifConverter_nativeCreateDecoder(JNIEnv*, jclass) { return 0; }
JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeDecode(JNIEnv*, jclass, jlong, jobject, jobject, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeDecodeRegion(JNIEnv*, jclass, jlong, jobject, jint, jint, jint, jint, jobject, jint, jint) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_com_oplus_media_OplusHeifConverter_nativeDestroyDecoder(JNIEnv*, jclass, jlong) {}
JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusHeifConverter_nativeGetDecodeFrame(JNIEnv*, jclass, jlong, jobject, jint, jboolean) { return nullptr; }
JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusHeifConverter_nativeGetRegionDecodeFrame(JNIEnv*, jclass, jlong, jobject, jint, jint, jint, jint, jint, jboolean, jint) { return nullptr; }
JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeHeifConvert(JNIEnv*, jclass, jobject, jbyteArray, jint, jobject, jbyteArray) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_com_oplus_media_OplusHeifConverter_nativeRecycle(JNIEnv*, jclass, jlong, jlong) {}
JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeRender(JNIEnv*, jclass, jbyteArray, jint, jint, jobject, jint) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusHeifConverter_nativeRenderDirectBuffer(JNIEnv*, jclass, jlong, jlong, jint, jint, jobject, jint) { return JNI_FALSE; }

JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifWriter_nativeCreate(JNIEnv*, jclass, jlong, jint, jint, jint, jint, jint, jint, jint) { return 0; }
JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifWriter_nativeCreateLivePhoto(JNIEnv*, jclass, jlong, jbyteArray, jbyteArray, jobject, jobject) { return 0; }
JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifWriter_nativeCreateLivePhotoByBmp(JNIEnv*, jclass, jlong, jobject, jbyteArray, jobject, jobject) { return 0; }
JNIEXPORT void JNICALL Java_com_oplus_media_OplusHeifWriter_nativeDestory(JNIEnv*, jclass, jlong) {}
JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifWriter_nativeProcessHeicPhotoFrame(JNIEnv*, jclass, jlong, jbyteArray, jbyteArray, jobject) { return 0; }
JNIEXPORT jlong JNICALL Java_com_oplus_media_OplusHeifWriter_nativeSetup(JNIEnv*, jclass) { return 0; }

JNIEXPORT jboolean JNICALL Java_com_oplus_media_OplusImageHdrImpl_nativeCompressAlpha8(JNIEnv*, jclass, jobject, jint, jint, jobject, jbyteArray) { return JNI_FALSE; }
JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusImageHdrImpl_nativeDecodeBaseJpeg(JNIEnv*, jclass, jobject, jbyteArray, jobject) { return nullptr; }
JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusImageHdrImpl_nativeDecodeGainmapAndMetadata(JNIEnv*, jclass, jobject, jbyteArray, jint) { return nullptr; }
JNIEXPORT jobject JNICALL Java_com_oplus_media_OplusImageHdrImpl_nativeDemuxFile(JNIEnv*, jclass, jobject, jbyteArray) { return nullptr; }

JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder__1prepare(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder__1setOutputFile(JNIEnv*, jobject, jobject, jlong, jlong) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_native_1finalize(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_native_1init(JNIEnv*, jclass) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_native_1reset(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_native_1setup(JNIEnv*, jobject, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setParameter(JNIEnv*, jobject, jstring) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_expandFile__Ljava_io_FileDescriptor_2JJI(JNIEnv*, jobject, jobject, jlong, jlong, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_expandFile__Ljava_lang_String_2I(JNIEnv*, jobject, jstring, jint) {}
JNIEXPORT jint JNICALL Java_com_oplus_media_OplusRecorder_getMaxAmplitude(JNIEnv*, jobject) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_media_OplusRecorder_getduration(JNIEnv*, jobject) { return 0; }
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_pause(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_release(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_resume(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setAudioEncoder(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setAudioSource(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setCamera(JNIEnv*, jobject, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setMaxDuration(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setMaxFileSize(JNIEnv*, jobject, jlong) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setOutputFormat(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setVideoEncoder(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setVideoFrameRate(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setVideoSize(JNIEnv*, jobject, jint, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_setVideoSource(JNIEnv*, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_start(JNIEnv*, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_media_OplusRecorder_stop(JNIEnv*, jobject) {}

JNIEXPORT jint JNICALL Java_com_oplus_obpf_BpfMap_nativeBpfFdGet(JNIEnv*, jclass, jstring, jint, jint, jint) { return -1; }
JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfMap_nativeDeleteMapEntry(JNIEnv*, jobject, jint, jbyteArray) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfMap_nativeFindMapEntry(JNIEnv*, jobject, jint, jbyteArray, jbyteArray) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfMap_nativeGetNextMapKey(JNIEnv*, jobject, jint, jbyteArray, jbyteArray) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_com_oplus_obpf_BpfMap_nativeWriteToMapEntry(JNIEnv*, jobject, jint, jbyteArray, jbyteArray, jint) {}

JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfUtils_nativeAttachRawTracePointProgram(JNIEnv*, jclass, jstring, jstring) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfUtils_nativeAttachTpBtfProgram(JNIEnv*, jclass, jstring) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_obpf_BpfUtils_nativeAttachTracePointProgram(JNIEnv*, jclass, jstring, jstring, jstring) { return JNI_FALSE; }

JNIEXPORT void JNICALL Java_com_oplus_phoenix_Phoenix_native_1set_1booterror(JNIEnv*, jclass, jstring) {}
JNIEXPORT void JNICALL Java_com_oplus_phoenix_Phoenix_native_1set_1bootstage(JNIEnv*, jclass, jstring) {}

JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_nativeInit(JNIEnv*, jclass) {}
JNIEXPORT jobject JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_cutAndScaleBitmap(JNIEnv*, jobject, jobject bitmap) { return bitmap; }
JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_releaseResouce(JNIEnv*, jobject) {}
JNIEXPORT jobject JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_scaleAndMaskBitmap__Landroid_content_Context_2I(JNIEnv*, jobject, jobject, jint) { return nullptr; }
JNIEXPORT jobject JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_scaleAndMaskBitmap__Landroid_graphics_Bitmap_2(JNIEnv*, jobject, jobject bitmap) { return bitmap; }
JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_setCutAndScalePram(JNIEnv*, jobject, jint, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_setMaskBitmap__Landroid_content_Context_2I(JNIEnv*, jobject, jobject, jint) {}
JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_setMaskBitmap__Landroid_graphics_Bitmap_2(JNIEnv*, jobject, jobject) {}
JNIEXPORT void JNICALL Java_com_oplus_theme_OplusMaskBitmapUtilities_setMaskBitmap__Landroid_graphics_Bitmap_2I(JNIEnv*, jobject, jobject, jint) {}

JNIEXPORT jint JNICALL Java_com_oplus_uifirst_ThreadSnooper_nativeSetUpTracePoint(JNIEnv*, jobject, jstring, jstring, jstring) { return -1; }

JNIEXPORT jintArray JNICALL Java_com_oplus_util_OplusChineseDateAndSolarDate_NativeChineseDateToSunDate(JNIEnv* env, jclass, jint, jint, jint) { return env->NewIntArray(4); }
JNIEXPORT jint JNICALL Java_com_oplus_util_OplusChineseDateAndSolarDate_NativeGetChineseLeapMonth(JNIEnv*, jclass, jint) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_util_OplusChineseDateAndSolarDate_NativeGetChineseMonthDays(JNIEnv*, jclass, jint, jint) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_util_OplusChineseDateAndSolarDate_NativeGetSunMonthDays(JNIEnv*, jclass, jint, jint) { return 0; }
JNIEXPORT jintArray JNICALL Java_com_oplus_util_OplusChineseDateAndSolarDate_NativeSunDateToChineseDate(JNIEnv* env, jclass, jint, jint, jint) { return env->NewIntArray(4); }

JNIEXPORT jstring JNICALL Java_com_oplus_util_ProcBridgeUtils_readNativeProcNode(JNIEnv* env, jclass, jstring) { return env->NewStringUTF(""); }
JNIEXPORT jint JNICALL Java_com_oplus_util_ProcBridgeUtils_writeNativeProcNode(JNIEnv*, jclass, jstring, jstring) { return -1; }

JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1close(JNIEnv*, jobject) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1closeStream(JNIEnv*, jobject, jint) { return 0; }
JNIEXPORT jstring JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1getChannelAddress(JNIEnv* env, jobject, jint) { return env->NewStringUTF(""); }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1getStreamBufferSize(JNIEnv*, jobject, jint) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1get_1out_1timestamp(JNIEnv*, jobject, jint, jobject, jint) { return -1; }
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1isAllowMuteCallDownLink(JNIEnv*, jobject) { return JNI_FALSE; }
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1isSupportAudioPatch(JNIEnv*, jobject) { return JNI_FALSE; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1open(JNIEnv*, jobject) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1openStream(JNIEnv*, jobject, jint, jint, jint, jint) { return -1; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1read(JNIEnv*, jobject, jint, jint, jint, jbyteArray) { return -1; }
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1registerReadableCallback(JNIEnv*, jobject, jobject) { return JNI_FALSE; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1standby(JNIEnv*, jobject, jint) { return -1; }
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1unregisterReadableCallback(JNIEnv*, jobject, jobject) { return JNI_FALSE; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_audio_AudioHalDevice_native_1write(JNIEnv*, jobject, jint, jint, jbyteArray) { return -1; }

JNIEXPORT jint JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1attachCamera(JNIEnv*, jobject, jstring, jobject) { return -1; }
JNIEXPORT void JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1detachCamera(JNIEnv*, jobject, jint) {}
JNIEXPORT jint JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1getNumberOfAttachedCameras(JNIEnv*, jobject) { return 0; }
JNIEXPORT jint JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1getNumberOfCameras(JNIEnv*, jobject) { return 0; }
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1isSupported(JNIEnv*, jobject) { return JNI_FALSE; }
JNIEXPORT void JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1onStateChanged(JNIEnv*, jobject, jint, jint) {}
JNIEXPORT jboolean JNICALL Java_com_oplus_vdc_camera_adapter_VirtualCameraAdapter_native_1switchTo(JNIEnv*, jobject, jint) { return JNI_FALSE; }

}
