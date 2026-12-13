package system.ext.loader.core;

import android.animation.IAnimationSocExt;
import android.view.animation.AnimationInfoCollector;

import com.oplus.cust.IOplusCfgFilePolicyExt;
import com.oplus.cust.OplusCfgFilePolicy;
import com.oplus.osense.IOplusUserAwareManagerExt;

import java.util.Map;

import oplus.util.IOplusGcSupressionExt;

public final class ExtLoader {
    private static final Map<Class<?>, Object> EXTENSIONS = Map.of(
            IOplusGcSupressionExt.class, new IOplusGcSupressionExt() {},
            IAnimationSocExt.class, new IAnimationSocExt() {},
            AnimationInfoCollector.IStatic.class, new AnimationInfoCollector.IStatic() {},
            IOplusUserAwareManagerExt.class, new IOplusUserAwareManagerExt() {},
            IOplusCfgFilePolicyExt.class, (IOplusCfgFilePolicyExt) OplusCfgFilePolicy::getCfgTopPriorityFile);

    private ExtLoader() {}

    public static <T> T create(Class<T> type) {
        return type.cast(EXTENSIONS.get(type));
    }

    public static <T> T create(Class<T> type, Object base) {
        return create(type);
    }

    public static <T> ExtBuilder<T> type(Class<T> type) {
        return new ExtBuilder<>(type);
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
