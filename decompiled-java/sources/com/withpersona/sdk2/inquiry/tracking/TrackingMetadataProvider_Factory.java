package com.withpersona.sdk2.inquiry.tracking;

import android.content.Context;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: loaded from: classes3.dex */
public final class TrackingMetadataProvider_Factory implements InterfaceC12697d<TrackingMetadataProvider> {
    private final InterfaceC12702i<Context> contextProvider;

    private TrackingMetadataProvider_Factory(InterfaceC12702i<Context> interfaceC12702i) {
        this.contextProvider = interfaceC12702i;
    }

    public static TrackingMetadataProvider_Factory create(InterfaceC12702i<Context> interfaceC12702i) {
        return new TrackingMetadataProvider_Factory(interfaceC12702i);
    }

    public static TrackingMetadataProvider newInstance(Context context) {
        return new TrackingMetadataProvider(context);
    }

    @Override // yt.InterfaceC13406a
    public TrackingMetadataProvider get() {
        return newInstance(this.contextProvider.get());
    }
}
