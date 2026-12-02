package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import hn.C6249w;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_MoshiFactory implements InterfaceC12697d<C6249w> {
    private final InterfaceC12702i<Set<JsonAdapterBinding<?>>> jsonAdapterBindingsProvider;
    private final InterfaceC12702i<Set<AbstractC6234h.e>> jsonAdapterFactoryProvider;
    private final InterfaceC12702i<Set<Object>> jsonAdaptersProvider;
    private final NetworkCoreModule module;

    private NetworkCoreModule_MoshiFactory(NetworkCoreModule networkCoreModule, InterfaceC12702i<Set<Object>> interfaceC12702i, InterfaceC12702i<Set<JsonAdapterBinding<?>>> interfaceC12702i2, InterfaceC12702i<Set<AbstractC6234h.e>> interfaceC12702i3) {
        this.module = networkCoreModule;
        this.jsonAdaptersProvider = interfaceC12702i;
        this.jsonAdapterBindingsProvider = interfaceC12702i2;
        this.jsonAdapterFactoryProvider = interfaceC12702i3;
    }

    public static NetworkCoreModule_MoshiFactory create(NetworkCoreModule networkCoreModule, InterfaceC12702i<Set<Object>> interfaceC12702i, InterfaceC12702i<Set<JsonAdapterBinding<?>>> interfaceC12702i2, InterfaceC12702i<Set<AbstractC6234h.e>> interfaceC12702i3) {
        return new NetworkCoreModule_MoshiFactory(networkCoreModule, interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    public static C6249w moshi(NetworkCoreModule networkCoreModule, Set<Object> set, Set<JsonAdapterBinding<?>> set2, Set<AbstractC6234h.e> set3) {
        return (C6249w) C12701h.m48415e(networkCoreModule.moshi(set, set2, set3));
    }

    @Override // yt.InterfaceC13406a
    public C6249w get() {
        return moshi(this.module, this.jsonAdaptersProvider.get(), this.jsonAdapterBindingsProvider.get(), this.jsonAdapterFactoryProvider.get());
    }
}
