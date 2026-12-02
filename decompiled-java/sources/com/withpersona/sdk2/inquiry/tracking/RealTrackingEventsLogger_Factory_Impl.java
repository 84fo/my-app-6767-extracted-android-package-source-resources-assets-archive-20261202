package com.withpersona.sdk2.inquiry.tracking;

import p543wt.C12698e;
import p543wt.InterfaceC12702i;
import yt.InterfaceC13406a;

/* JADX INFO: loaded from: classes3.dex */
public final class RealTrackingEventsLogger_Factory_Impl implements RealTrackingEventsLogger.Factory {
    private final C14286RealTrackingEventsLogger_Factory delegateFactory;

    public RealTrackingEventsLogger_Factory_Impl(C14286RealTrackingEventsLogger_Factory c14286RealTrackingEventsLogger_Factory) {
        this.delegateFactory = c14286RealTrackingEventsLogger_Factory;
    }

    public static InterfaceC12702i<RealTrackingEventsLogger.Factory> createFactoryProvider(C14286RealTrackingEventsLogger_Factory c14286RealTrackingEventsLogger_Factory) {
        return C12698e.m48403a(new RealTrackingEventsLogger_Factory_Impl(c14286RealTrackingEventsLogger_Factory));
    }

    @Override // com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger.Factory
    public RealTrackingEventsLogger create(String str) {
        return this.delegateFactory.get(str);
    }

    public static InterfaceC13406a<RealTrackingEventsLogger.Factory> create(C14286RealTrackingEventsLogger_Factory c14286RealTrackingEventsLogger_Factory) {
        return C12698e.m48403a(new RealTrackingEventsLogger_Factory_Impl(c14286RealTrackingEventsLogger_Factory));
    }
}
