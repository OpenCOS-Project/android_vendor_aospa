package system.ext.loader.core;

import android.animation.IAnimationSocExt;
import android.os.SystemProperties;
import android.util.Log;
import android.view.animation.AnimationInfoCollector;

import com.oplus.cust.IOplusCfgFilePolicyExt;
import com.oplus.cust.OplusCfgFilePolicy;
import com.oplus.osense.IOplusUserAwareManagerExt;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

import oplus.util.IOplusGcSupressionExt;

public final class ExtLoader {
    private static final String TAG = "ExtLoader";
    private static final Map<Class<?>, Object> EXTENSIONS = Map.of(
            IOplusGcSupressionExt.class, new IOplusGcSupressionExt() {},
            IAnimationSocExt.class, new IAnimationSocExt() {},
            AnimationInfoCollector.IStatic.class, new AnimationInfoCollector.IStatic() {},
            IOplusUserAwareManagerExt.class, new IOplusUserAwareManagerExt() {},
            IOplusCfgFilePolicyExt.class, (IOplusCfgFilePolicyExt) OplusCfgFilePolicy::getCfgTopPriorityFile);
    private static boolean sPreloadAttempted;

    private ExtLoader() {}

    public static <T> T create(Class<T> type) {
        return create(type, null);
    }

    public static <T> T create(Class<T> type, Object base) {
        T ext = createOrNull(type, base);
        if (ext != null) {
            return ext;
        }
        Object hardcoded = EXTENSIONS.get(type);
        if (hardcoded != null) {
            return type.cast(hardcoded);
        }
        return createDummy(type);
    }

    public static <T> T createOrNull(Class<T> type, Object base) {
        if (type == null || !isEnabled(type)) {
            return null;
        }
        try {
            ExtCreator creator = ExtRegistry.getExt(type);
            if (creator == null && ExtRegistry.size() == 0) {
                preloadOnce();
                creator = ExtRegistry.getExt(type);
            }
            if (creator == null) {
                return null;
            }
            Object ext = creator.createExtWith(base);
            if (ext == null) {
                Log.w(TAG, "createExtWith returned null for " + type.getName());
                return null;
            }
            return type.cast(ext);
        } catch (Throwable t) {
            Log.e(TAG, "create failed for " + type.getName(), t);
            return null;
        }
    }

    public static <T> ExtBuilder<T> type(Class<T> type) {
        return new ExtBuilder<>(type);
    }

    private static boolean isEnabled(Class<?> type) {
        if (!SystemProperties.getBoolean("persist.opencolor.ext.enable", true)) {
            return false;
        }
        String name = type.getName();
        String prefix = "com.android.server.";
        if (name.startsWith(prefix)) {
            String rest = name.substring(prefix.length());
            int dot = rest.indexOf('.');
            if (dot > 0) {
                String family = rest.substring(0, dot);
                return SystemProperties.getBoolean("persist.opencolor.ext." + family, true);
            }
        }
        return true;
    }

    private static void preloadOnce() {
        synchronized (ExtLoader.class) {
            if (sPreloadAttempted) {
                return;
            }
            sPreloadAttempted = true;
        }
        try {
            Class<?> clazz = Class.forName("com.android.internal.os.RuntimeInitExtImpl");
            Method preload = clazz.getMethod("preload", ClassLoader.class);
            preload.invoke(null, ExtLoader.class.getClassLoader());
        } catch (Throwable t) {
            Log.e(TAG, "RuntimeInitExtImpl preload failed", t);
        }
    }

    private static <T> T createDummy(Class<T> type) {
        if (!type.isInterface()) {
            return null;
        }
        try {
            Object proxy = Proxy.newProxyInstance(type.getClassLoader(),
                    new Class<?>[] {type}, new DummyHandler(type));
            return type.cast(proxy);
        } catch (Throwable t) {
            Log.e(TAG, "createDummy failed for " + type.getName(), t);
            return null;
        }
    }

    private static final class DummyHandler implements InvocationHandler {
        private final Class<?> mType;

        DummyHandler(Class<?> type) {
            mType = type;
        }

        @Override
        public Object invoke(Object proxy, Method method, Object[] args) {
            String name = method.getName();
            if ("toString".equals(name)) {
                return "ExtDummy(" + mType.getName() + ")";
            }
            if ("hashCode".equals(name)) {
                return System.identityHashCode(proxy);
            }
            if ("equals".equals(name)) {
                return proxy == args[0];
            }
            Class<?> returnType = method.getReturnType();
            if (returnType == boolean.class) {
                return false;
            }
            if (returnType == byte.class) {
                return (byte) 0;
            }
            if (returnType == short.class) {
                return (short) 0;
            }
            if (returnType == int.class) {
                return 0;
            }
            if (returnType == long.class) {
                return 0L;
            }
            if (returnType == float.class) {
                return 0f;
            }
            if (returnType == double.class) {
                return 0d;
            }
            if (returnType == char.class) {
                return '\0';
            }
            return null;
        }
    }

    public static final class ExtBuilder<T> {
        private final Class<T> mType;

        private ExtBuilder(Class<T> type) {
            mType = type;
        }

        public T create() {
            return ExtLoader.create(mType);
        }
    }
}
