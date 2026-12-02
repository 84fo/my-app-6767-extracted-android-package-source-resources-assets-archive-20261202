package com.withpersona.sdk2.inquiry.tracking;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsModule_TrackingEventsLoggerFactory implements InterfaceC12697d<TrackingEventsLogger> {
    private final InterfaceC12702i<RealTrackingEventsLogger.Factory> factoryProvider;
    private final TrackingEventsModule module;

    private TrackingEventsModule_TrackingEventsLoggerFactory(TrackingEventsModule trackingEventsModule, InterfaceC12702i<RealTrackingEventsLogger.Factory> interfaceC12702i) {
        this.module = trackingEventsModule;
        this.factoryProvider = interfaceC12702i;
    }

    public static TrackingEventsModule_TrackingEventsLoggerFactory create(TrackingEventsModule trackingEventsModule, InterfaceC12702i<RealTrackingEventsLogger.Factory> interfaceC12702i) {
        return new TrackingEventsModule_TrackingEventsLoggerFactory(trackingEventsModule, interfaceC12702i);
    }

    public static TrackingEventsLogger trackingEventsLogger(TrackingEventsModule trackingEventsModule, RealTrackingEventsLogger.Factory factory) {
        return (TrackingEventsLogger) C12701h.m48415e(trackingEventsModule.trackingEventsLogger(factory));
    }

    @Override // yt.InterfaceC13406a
    public TrackingEventsLogger get() {
        return trackingEventsLogger(this.module, this.factoryProvider.get());
    }
}
