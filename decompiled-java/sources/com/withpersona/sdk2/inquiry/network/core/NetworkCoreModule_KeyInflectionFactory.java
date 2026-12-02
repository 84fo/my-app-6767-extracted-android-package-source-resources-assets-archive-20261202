package com.withpersona.sdk2.inquiry.network.core;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_KeyInflectionFactory implements InterfaceC12697d<String> {
    private final NetworkCoreModule module;

    private NetworkCoreModule_KeyInflectionFactory(NetworkCoreModule networkCoreModule) {
        this.module = networkCoreModule;
    }

    public static NetworkCoreModule_KeyInflectionFactory create(NetworkCoreModule networkCoreModule) {
        return new NetworkCoreModule_KeyInflectionFactory(networkCoreModule);
    }

    public static String keyInflection(NetworkCoreModule networkCoreModule) {
        return (String) C12701h.m48415e(networkCoreModule.keyInflection());
    }

    @Override // yt.InterfaceC13406a
    public String get() {
        return keyInflection(this.module);
    }
}
