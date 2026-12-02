package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory implements InterfaceC12697d<Set<AbstractC6234h.e>> {

    public static final class InstanceHolder {
        static final NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory INSTANCE = new NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkCoreModule_ProvideMoshiJsonAdapterFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
        return (Set) C12701h.m48415e(NetworkCoreModule.provideMoshiJsonAdapterFactory());
    }

    @Override // yt.InterfaceC13406a
    public Set<AbstractC6234h.e> get() {
        return provideMoshiJsonAdapterFactory();
    }
}
