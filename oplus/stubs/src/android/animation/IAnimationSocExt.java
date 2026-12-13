package android.animation;

public interface IAnimationSocExt {
    default void hookEnableAnimationCtrl(int type, boolean enabled) {}
    default void hookInterpolation(boolean enabled) {}
    default void hookUpdateAnimScenario(int scenario) {}
}
