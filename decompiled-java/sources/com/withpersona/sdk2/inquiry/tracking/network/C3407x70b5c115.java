package com.withpersona.sdk2.inquiry.tracking.network;

import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_Companion_ProvideMoshiJsonAdapterFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3407x70b5c115 implements InterfaceC12697d<Set<Object>> {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_Companion_ProvideMoshiJsonAdapterFactory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3407x70b5c115 INSTANCE = new C3407x70b5c115();

        private InstanceHolder() {
        }
    }

    public static C3407x70b5c115 create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Object> provideMoshiJsonAdapter() {
        return (Set) C12701h.m48415e(TrackingEventsServiceModule.INSTANCE.provideMoshiJsonAdapter());
    }

    @Override // yt.InterfaceC13406a
    public Set<Object> get() {
        return provideMoshiJsonAdapter();
    }
}
