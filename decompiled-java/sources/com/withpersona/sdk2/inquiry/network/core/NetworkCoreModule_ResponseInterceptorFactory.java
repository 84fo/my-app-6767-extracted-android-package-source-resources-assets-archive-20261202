package com.withpersona.sdk2.inquiry.network.core;

import mv.InterfaceC8387a0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_ResponseInterceptorFactory implements InterfaceC12697d<InterfaceC8387a0> {
    private final NetworkCoreModule module;
    private final InterfaceC12702i<NetworkStateManager> networkStateManagerProvider;

    private NetworkCoreModule_ResponseInterceptorFactory(NetworkCoreModule networkCoreModule, InterfaceC12702i<NetworkStateManager> interfaceC12702i) {
        this.module = networkCoreModule;
        this.networkStateManagerProvider = interfaceC12702i;
    }

    public static NetworkCoreModule_ResponseInterceptorFactory create(NetworkCoreModule networkCoreModule, InterfaceC12702i<NetworkStateManager> interfaceC12702i) {
        return new NetworkCoreModule_ResponseInterceptorFactory(networkCoreModule, interfaceC12702i);
    }

    public static InterfaceC8387a0 responseInterceptor(NetworkCoreModule networkCoreModule, NetworkStateManager networkStateManager) {
        return (InterfaceC8387a0) C12701h.m48415e(networkCoreModule.responseInterceptor(networkStateManager));
    }

    @Override // yt.InterfaceC13406a
    public InterfaceC8387a0 get() {
        return responseInterceptor(this.module, this.networkStateManagerProvider.get());
    }
}
