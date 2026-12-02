package com.withpersona.sdk2.inquiry.tracking;

import hn.AbstractC6234h;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory implements InterfaceC12697d<Set<AbstractC6234h.e>> {
    private final TrackingEventsModule module;

    private TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory(TrackingEventsModule trackingEventsModule) {
        this.module = trackingEventsModule;
    }

    public static TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory create(TrackingEventsModule trackingEventsModule) {
        return new TrackingEventsModule_ProvideMoshiJsonAdapterFactoryFactory(trackingEventsModule);
    }

    public static Set<AbstractC6234h.e> provideMoshiJsonAdapterFactory(TrackingEventsModule trackingEventsModule) {
        return (Set) C12701h.m48415e(trackingEventsModule.provideMoshiJsonAdapterFactory());
    }

    @Override // yt.InterfaceC13406a
    public Set<AbstractC6234h.e> get() {
        return provideMoshiJsonAdapterFactory(this.module);
    }
}
