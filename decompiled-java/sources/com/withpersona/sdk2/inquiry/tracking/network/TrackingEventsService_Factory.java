package com.withpersona.sdk2.inquiry.tracking.network;

import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsService_Factory implements InterfaceC12697d<TrackingEventsService> {
    private final InterfaceC12702i<TrackingEventsServiceApi> trackingEventsServiceApiProvider;

    private TrackingEventsService_Factory(InterfaceC12702i<TrackingEventsServiceApi> interfaceC12702i) {
        this.trackingEventsServiceApiProvider = interfaceC12702i;
    }

    public static TrackingEventsService_Factory create(InterfaceC12702i<TrackingEventsServiceApi> interfaceC12702i) {
        return new TrackingEventsService_Factory(interfaceC12702i);
    }

    public static TrackingEventsService newInstance(TrackingEventsServiceApi trackingEventsServiceApi) {
        return new TrackingEventsService(trackingEventsServiceApi);
    }

    @Override // yt.InterfaceC13406a
    public TrackingEventsService get() {
        return newInstance(this.trackingEventsServiceApiProvider.get());
    }
}
