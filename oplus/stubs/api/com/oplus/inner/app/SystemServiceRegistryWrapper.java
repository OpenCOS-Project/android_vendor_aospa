package com.oplus.inner.app;

public final class SystemServiceRegistryWrapper {
    public static Object getFetcher(String service) {
        return null;
    }

    public static final class CachedServiceFetcherWrapper {
        public static int getCacheIndex(Object fetcher) {
            return -1;
        }
    }

    public static final class StaticServiceFetcherWrapper {
        public static void setCachedInstance(Object fetcher, Object instance) {}
    }
}
