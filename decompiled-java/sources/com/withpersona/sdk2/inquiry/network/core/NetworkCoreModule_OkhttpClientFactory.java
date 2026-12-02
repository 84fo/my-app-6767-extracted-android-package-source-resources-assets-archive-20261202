package com.withpersona.sdk2.inquiry.network.core;

import android.content.Context;
import java.util.Map;
import java.util.Set;
import mo.InterfaceC8129b;
import mo.InterfaceC8141k;
import mv.C8393d0;
import mv.InterfaceC8387a0;
import p033bq.C1386e;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_OkhttpClientFactory implements InterfaceC12697d<C8393d0> {
    private final InterfaceC12702i<Context> contextProvider;
    private final InterfaceC12702i<InterfaceC8129b> deviceInfoProvider;
    private final InterfaceC12702i<InterfaceC8141k> deviceVendorIDProvider;
    private final InterfaceC12702i<Map<String, String>> headersProvider;
    private final InterfaceC12702i<Set<InterfaceC8387a0>> interceptorsProvider;
    private final InterfaceC12702i<C1386e.a> loggerFactoryProvider;
    private final NetworkCoreModule module;
    private final InterfaceC12702i<NetworkStateManager> networkStateManagerProvider;

    private NetworkCoreModule_OkhttpClientFactory(NetworkCoreModule networkCoreModule, InterfaceC12702i<Set<InterfaceC8387a0>> interfaceC12702i, InterfaceC12702i<Map<String, String>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3, InterfaceC12702i<InterfaceC8141k> interfaceC12702i4, InterfaceC12702i<InterfaceC8129b> interfaceC12702i5, InterfaceC12702i<C1386e.a> interfaceC12702i6, InterfaceC12702i<NetworkStateManager> interfaceC12702i7) {
        this.module = networkCoreModule;
        this.interceptorsProvider = interfaceC12702i;
        this.headersProvider = interfaceC12702i2;
        this.contextProvider = interfaceC12702i3;
        this.deviceVendorIDProvider = interfaceC12702i4;
        this.deviceInfoProvider = interfaceC12702i5;
        this.loggerFactoryProvider = interfaceC12702i6;
        this.networkStateManagerProvider = interfaceC12702i7;
    }

    public static NetworkCoreModule_OkhttpClientFactory create(NetworkCoreModule networkCoreModule, InterfaceC12702i<Set<InterfaceC8387a0>> interfaceC12702i, InterfaceC12702i<Map<String, String>> interfaceC12702i2, InterfaceC12702i<Context> interfaceC12702i3, InterfaceC12702i<InterfaceC8141k> interfaceC12702i4, InterfaceC12702i<InterfaceC8129b> interfaceC12702i5, InterfaceC12702i<C1386e.a> interfaceC12702i6, InterfaceC12702i<NetworkStateManager> interfaceC12702i7) {
        return new NetworkCoreModule_OkhttpClientFactory(networkCoreModule, interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7);
    }

    public static C8393d0 okhttpClient(NetworkCoreModule networkCoreModule, Set<InterfaceC8387a0> set, Map<String, String> map, Context context, InterfaceC8141k interfaceC8141k, InterfaceC8129b interfaceC8129b, C1386e.a aVar, NetworkStateManager networkStateManager) {
        return (C8393d0) C12701h.m48415e(networkCoreModule.okhttpClient(set, map, context, interfaceC8141k, interfaceC8129b, aVar, networkStateManager));
    }

    @Override // yt.InterfaceC13406a
    public C8393d0 get() {
        return okhttpClient(this.module, this.interceptorsProvider.get(), this.headersProvider.get(), this.contextProvider.get(), this.deviceVendorIDProvider.get(), this.deviceInfoProvider.get(), this.loggerFactoryProvider.get(), this.networkStateManagerProvider.get());
    }
}
