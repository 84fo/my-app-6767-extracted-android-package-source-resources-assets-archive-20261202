package com.withpersona.sdk2.inquiry.tracking.network;

import p445sw.C11158y;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_ProvideTrackingEventsServiceApiFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3409xcdd31602 implements InterfaceC12697d<TrackingEventsServiceApi> {
    private final TrackingEventsServiceModule module;
    private final InterfaceC12702i<C11158y> retrofitProvider;

    private C3409xcdd31602(TrackingEventsServiceModule trackingEventsServiceModule, InterfaceC12702i<C11158y> interfaceC12702i) {
        this.module = trackingEventsServiceModule;
        this.retrofitProvider = interfaceC12702i;
    }

    public static C3409xcdd31602 create(TrackingEventsServiceModule trackingEventsServiceModule, InterfaceC12702i<C11158y> interfaceC12702i) {
        return new C3409xcdd31602(trackingEventsServiceModule, interfaceC12702i);
    }

    public static TrackingEventsServiceApi provideTrackingEventsServiceApi(TrackingEventsServiceModule trackingEventsServiceModule, C11158y c11158y) {
        return (TrackingEventsServiceApi) C12701h.m48415e(trackingEventsServiceModule.provideTrackingEventsServiceApi(c11158y));
    }

    @Override // yt.InterfaceC13406a
    public TrackingEventsServiceApi get() {
        return provideTrackingEventsServiceApi(this.module, this.retrofitProvider.get());
    }
}
