package android.view.animation;

public interface AnimationInfoCollector {
    interface IStatic {
        default long checkDoFrameSkipState(long frameTimeNanos, long now) {
            return 0;
        }

        default void setAnimationInfoEnabled(boolean enabled) {}
        default void updateFrameCount(long frameTimeNanos) {}
    }
}
