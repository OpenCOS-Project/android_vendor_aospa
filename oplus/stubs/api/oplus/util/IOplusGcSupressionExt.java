package oplus.util;

public interface IOplusGcSupressionExt {
    default void callGcSupression(int type, int duration) {}
    default void callGcDesupression(int type) {}
}
