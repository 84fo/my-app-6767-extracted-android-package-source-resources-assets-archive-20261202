package com.withpersona.sdk2.inquiry.tracking.network;

import android.content.Context;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsServiceModule_ProvideContextFactory implements InterfaceC12697d<Context> {
    private final TrackingEventsServiceModule module;

    private TrackingEventsServiceModule_ProvideContextFactory(TrackingEventsServiceModule trackingEventsServiceModule) {
        this.module = trackingEventsServiceModule;
    }

    public static TrackingEventsServiceModule_ProvideContextFactory create(TrackingEventsServiceModule trackingEventsServiceModule) {
        return new TrackingEventsServiceModule_ProvideContextFactory(trackingEventsServiceModule);
    }

    public static Context provideContext(TrackingEventsServiceModule trackingEventsServiceModule) {
        return (Context) C12701h.m48415e(trackingEventsServiceModule.getContext());
    }

    @Override // yt.InterfaceC13406a
    public Context get() {
        return provideContext(this.module);
    }
}
