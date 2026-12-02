package com.withpersona.sdk2.inquiry.network.dto;

import hn.AbstractC6234h;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.NetworkInquiryModule_Companion_ProvideMoshiJsonAdapterFactoryFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3312x986d2149 implements InterfaceC12697d<Set<AbstractC6234h.e>> {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.network.dto.NetworkInquiryModule_Companion_ProvideMoshiJsonAdapterFactoryFactory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3312x986d2149 INSTANCE = new C3312x986d2149();

        private InstanceHolder() {
        }
    }

    public static C3312x986d2149 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
        return (Set) C12701h.m48415e(NetworkInquiryModule.INSTANCE.provideMoshiJsonAdapterFactory());
    }

    @Override // yt.InterfaceC13406a
    public Set<AbstractC6234h.e> get() {
        return provideMoshiJsonAdapterFactory();
    }
}
