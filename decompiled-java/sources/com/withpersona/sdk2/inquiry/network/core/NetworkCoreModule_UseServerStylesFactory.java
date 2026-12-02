package com.withpersona.sdk2.inquiry.network.core;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_UseServerStylesFactory implements InterfaceC12697d<String> {
    private final NetworkCoreModule module;

    private NetworkCoreModule_UseServerStylesFactory(NetworkCoreModule networkCoreModule) {
        this.module = networkCoreModule;
    }

    public static NetworkCoreModule_UseServerStylesFactory create(NetworkCoreModule networkCoreModule) {
        return new NetworkCoreModule_UseServerStylesFactory(networkCoreModule);
    }

    public static String useServerStyles(NetworkCoreModule networkCoreModule) {
        return (String) C12701h.m48415e(networkCoreModule.useServerStyles());
    }

    @Override // yt.InterfaceC13406a
    public String get() {
        return useServerStyles(this.module);
    }
}
