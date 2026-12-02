package com.withpersona.sdk2.inquiry.network.dto;

import hn.AbstractC6234h;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory implements InterfaceC12697d<Set<AbstractC6234h.e>> {

    public static final class InstanceHolder {
        static final NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory INSTANCE = new NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory();

        private InstanceHolder() {
        }
    }

    public static NetworkInquiryModule_ProvideMoshiJsonAdapterFactoryFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory() {
        return (Set) C12701h.m48415e(NetworkInquiryModule.provideMoshiJsonAdapterFactory());
    }

    @Override // yt.InterfaceC13406a
    public Set<AbstractC6234h.e> get() {
        return provideMoshiJsonAdapterFactory();
    }
}
