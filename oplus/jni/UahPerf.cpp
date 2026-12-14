#include <jni.h>

namespace {

jint featureStatus(JNIEnv*, jclass, jint) {
    return 0;
}

jint eventAcquire(JNIEnv*, jclass, jint, jstring, jstring, jint, jobject) {
    return -1;
}

jstring history(JNIEnv* env, jclass) {
    return env->NewStringUTF("start:[[0]]end");
}

jint modeStatus(JNIEnv*, jclass, jstring, jint) {
    return 0;
}

jstring readFile(JNIEnv* env, jclass, jstring, jint) {
    return env->NewStringUTF("");
}

void release(JNIEnv*, jclass, jint) {}

jint resourceAcquire(JNIEnv*, jclass, jobject, jint, jstring, jint) {
    return -1;
}

jint ruleControl(JNIEnv*, jclass, jint, jint, jobject) {
    return 0;
}

const JNINativeMethod methods[] = {
        {"nativeGetFeatureStatus", "(I)I", reinterpret_cast<void*>(featureStatus)},
        {"nativeUahEventAcquire", "(ILjava/lang/String;Ljava/lang/String;ILjava/util/List;)I",
         reinterpret_cast<void*>(eventAcquire)},
        {"nativeUahGetHistory", "()Ljava/lang/String;", reinterpret_cast<void*>(history)},
        {"nativeUahGetModeStatus", "(Ljava/lang/String;I)I", reinterpret_cast<void*>(modeStatus)},
        {"nativeUahReadFile", "(Ljava/lang/String;I)Ljava/lang/String;",
         reinterpret_cast<void*>(readFile)},
        {"nativeUahRelease", "(I)V", reinterpret_cast<void*>(release)},
        {"nativeUahResAcquire", "(Ljava/util/List;ILjava/lang/String;I)I",
         reinterpret_cast<void*>(resourceAcquire)},
        {"nativeUahRuleCtrl", "(IILjava/util/List;)I", reinterpret_cast<void*>(ruleControl)},
};

}

extern "C" JNIEXPORT jint JNICALL JNI_OnLoad(JavaVM* vm, void*) {
    JNIEnv* env = nullptr;
    if (vm->GetEnv(reinterpret_cast<void**>(&env), JNI_VERSION_1_6) != JNI_OK) {
        return JNI_ERR;
    }
    jclass manager = env->FindClass("com/oplus/uah/UAHPerfManager");
    if (!manager) {
        return JNI_ERR;
    }
    const jint result = env->RegisterNatives(manager, methods, sizeof(methods) / sizeof(methods[0]));
    env->DeleteLocalRef(manager);
    return result == JNI_OK ? JNI_VERSION_1_6 : JNI_ERR;
}
