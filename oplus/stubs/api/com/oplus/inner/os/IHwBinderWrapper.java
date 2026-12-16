package com.oplus.inner.os;

import android.os.IHwBinder;
import android.os.RemoteException;

public final class IHwBinderWrapper {
    private final IHwBinder binder;

    public IHwBinderWrapper(Object binder) {
        this.binder = (IHwBinder) binder;
    }

    public void linkToDeath(DeathRecipientWrapper recipient, long cookie) throws RemoteException {
        binder.linkToDeath(recipient, cookie);
    }

    public abstract static class DeathRecipientWrapper implements IHwBinder.DeathRecipient {
        public DeathRecipientWrapper() {}

        @Override
        public abstract void serviceDied(long cookie);
    }
}
