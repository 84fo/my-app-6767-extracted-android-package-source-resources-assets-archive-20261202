package com.withpersona.sdk2.inquiry.network.core;

import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkStateManager_Factory implements InterfaceC12697d<NetworkStateManager> {

    public static final class InstanceHolder {
        static final NetworkStateManager_Factory INSTANCE = new NetworkStateManager_Factory();

        private InstanceHolder() {
        }
    }

    public static NetworkStateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NetworkStateManager newInstance() {
        return new NetworkStateManager();
    }

    @Override // yt.InterfaceC13406a
    public NetworkStateManager get() {
        return newInstance();
    }
}
