package com.withpersona.sdk2.inquiry.network.core;

import hn.AbstractC6234h;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_Companion_ProvideMoshiJsonAdapterFactoryFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3301x1677dd3d implements InterfaceC12697d<Set<AbstractC6234h.e>> {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.core.NetworkCoreModule_Companion_ProvideMoshiJsonAdapterFactoryFactory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3301x1677dd3d INSTANCE = new C3301x1677dd3d();

        private InstanceHolder() {
        }
    }

    public static C3301x1677dd3d create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
        return (Set) C12701h.m48415e(NetworkCoreModule.Companion.provideMoshiJsonAdapterFactory());
    }

    @Override // yt.InterfaceC13406a
    public Set<AbstractC6234h.e> get() {
        return provideMoshiJsonAdapterFactory();
    }
}
