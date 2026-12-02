package com.withpersona.sdk2.inquiry.network.core;

import hn.C6249w;
import mv.InterfaceC8387a0;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_InterceptorFactory implements InterfaceC12697d<InterfaceC8387a0> {
    private final NetworkCoreModule module;
    private final InterfaceC12702i<C6249w> moshiProvider;

    private NetworkCoreModule_InterceptorFactory(NetworkCoreModule networkCoreModule, InterfaceC12702i<C6249w> interfaceC12702i) {
        this.module = networkCoreModule;
        this.moshiProvider = interfaceC12702i;
    }

    public static NetworkCoreModule_InterceptorFactory create(NetworkCoreModule networkCoreModule, InterfaceC12702i<C6249w> interfaceC12702i) {
        return new NetworkCoreModule_InterceptorFactory(networkCoreModule, interfaceC12702i);
    }

    public static InterfaceC8387a0 interceptor(NetworkCoreModule networkCoreModule, C6249w c6249w) {
        return (InterfaceC8387a0) C12701h.m48415e(networkCoreModule.interceptor(c6249w));
    }

    @Override // yt.InterfaceC13406a
    public InterfaceC8387a0 get() {
        return interceptor(this.module, this.moshiProvider.get());
    }
}
