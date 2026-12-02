package com.withpersona.sdk2.inquiry.tracking.network;

import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsServiceModule_ProvideMoshiJsonAdapterFactory implements InterfaceC12697d<Set<Object>> {

    public static final class InstanceHolder {
        static final TrackingEventsServiceModule_ProvideMoshiJsonAdapterFactory INSTANCE = new TrackingEventsServiceModule_ProvideMoshiJsonAdapterFactory();

        private InstanceHolder() {
        }
    }

    public static TrackingEventsServiceModule_ProvideMoshiJsonAdapterFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<Object> provideMoshiJsonAdapter() {
        return (Set) C12701h.m48415e(TrackingEventsServiceModule.provideMoshiJsonAdapter());
    }

    @Override // yt.InterfaceC13406a
    public Set<Object> get() {
        return provideMoshiJsonAdapter();
    }
}
