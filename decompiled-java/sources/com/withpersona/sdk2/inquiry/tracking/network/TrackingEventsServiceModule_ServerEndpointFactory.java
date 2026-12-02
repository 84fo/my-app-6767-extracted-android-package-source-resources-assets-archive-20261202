package com.withpersona.sdk2.inquiry.tracking.network;

import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingEventsServiceModule_ServerEndpointFactory implements InterfaceC12697d<String> {
    private final TrackingEventsServiceModule module;

    private TrackingEventsServiceModule_ServerEndpointFactory(TrackingEventsServiceModule trackingEventsServiceModule) {
        this.module = trackingEventsServiceModule;
    }

    public static TrackingEventsServiceModule_ServerEndpointFactory create(TrackingEventsServiceModule trackingEventsServiceModule) {
        return new TrackingEventsServiceModule_ServerEndpointFactory(trackingEventsServiceModule);
    }

    public static String serverEndpoint(TrackingEventsServiceModule trackingEventsServiceModule) {
        return (String) C12701h.m48415e(trackingEventsServiceModule.getTrackingEventsServiceServerEndpoint());
    }

    @Override // yt.InterfaceC13406a
    public String get() {
        return serverEndpoint(this.module);
    }
}
