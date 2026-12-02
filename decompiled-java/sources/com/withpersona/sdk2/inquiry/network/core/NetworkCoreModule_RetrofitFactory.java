package com.withpersona.sdk2.inquiry.network.core;

import hn.C6249w;
import mv.C8393d0;
import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_RetrofitFactory implements InterfaceC12697d<C11158y> {
    private final NetworkCoreModule module;
    private final InterfaceC12702i<C6249w> moshiProvider;
    private final InterfaceC12702i<C8393d0> okHttpClientProvider;
    private final InterfaceC12702i<String> serverEndpointProvider;

    private NetworkCoreModule_RetrofitFactory(NetworkCoreModule networkCoreModule, InterfaceC12702i<String> interfaceC12702i, InterfaceC12702i<C8393d0> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3) {
        this.module = networkCoreModule;
        this.serverEndpointProvider = interfaceC12702i;
        this.okHttpClientProvider = interfaceC12702i2;
        this.moshiProvider = interfaceC12702i3;
    }

    public static NetworkCoreModule_RetrofitFactory create(NetworkCoreModule networkCoreModule, InterfaceC12702i<String> interfaceC12702i, InterfaceC12702i<C8393d0> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3) {
        return new NetworkCoreModule_RetrofitFactory(networkCoreModule, interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    public static C11158y retrofit(NetworkCoreModule networkCoreModule, String str, C8393d0 c8393d0, C6249w c6249w) {
        return (C11158y) C12701h.m48415e(networkCoreModule.retrofit(str, c8393d0, c6249w));
    }

    @Override // yt.InterfaceC13406a
    public C11158y get() {
        return retrofit(this.module, this.serverEndpointProvider.get(), this.okHttpClientProvider.get(), this.moshiProvider.get());
    }
}
