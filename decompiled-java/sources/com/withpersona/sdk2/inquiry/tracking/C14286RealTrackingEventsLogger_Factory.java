package com.withpersona.sdk2.inquiry.tracking;

import android.content.Context;
import com.withpersona.sdk2.inquiry.network.core.NetworkStateManager;
import er.C4468c;
import hn.C6249w;
import p019av.InterfaceC1021p0;
import p543wt.InterfaceC12702i;
import to.C11430e;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C14286RealTrackingEventsLogger_Factory {
    private final InterfaceC12702i<TrackingEventsCache> cacheProvider;
    private final InterfaceC12702i<Context> contextProvider;
    private final InterfaceC12702i<InterfaceC1021p0> coroutineScopeProvider;
    private final InterfaceC12702i<C11430e> featureFlagManagerProvider;
    private final InterfaceC12702i<TrackingMetadataProvider> metadataProvider;
    private final InterfaceC12702i<C6249w> moshiProvider;
    private final InterfaceC12702i<NetworkStateManager> networkStateManagerProvider;
    private final InterfaceC12702i<C4468c> sdkFilesManagerProvider;

    private C14286RealTrackingEventsLogger_Factory(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<TrackingEventsCache> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3, InterfaceC12702i<TrackingMetadataProvider> interfaceC12702i4, InterfaceC12702i<C4468c> interfaceC12702i5, InterfaceC12702i<C11430e> interfaceC12702i6, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i7, InterfaceC12702i<NetworkStateManager> interfaceC12702i8) {
        this.contextProvider = interfaceC12702i;
        this.cacheProvider = interfaceC12702i2;
        this.moshiProvider = interfaceC12702i3;
        this.metadataProvider = interfaceC12702i4;
        this.sdkFilesManagerProvider = interfaceC12702i5;
        this.featureFlagManagerProvider = interfaceC12702i6;
        this.coroutineScopeProvider = interfaceC12702i7;
        this.networkStateManagerProvider = interfaceC12702i8;
    }

    public static C14286RealTrackingEventsLogger_Factory create(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<TrackingEventsCache> interfaceC12702i2, InterfaceC12702i<C6249w> interfaceC12702i3, InterfaceC12702i<TrackingMetadataProvider> interfaceC12702i4, InterfaceC12702i<C4468c> interfaceC12702i5, InterfaceC12702i<C11430e> interfaceC12702i6, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i7, InterfaceC12702i<NetworkStateManager> interfaceC12702i8) {
        return new C14286RealTrackingEventsLogger_Factory(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5, interfaceC12702i6, interfaceC12702i7, interfaceC12702i8);
    }

    public static RealTrackingEventsLogger newInstance(Context context, TrackingEventsCache trackingEventsCache, C6249w c6249w, TrackingMetadataProvider trackingMetadataProvider, C4468c c4468c, C11430e c11430e, String str, InterfaceC1021p0 interfaceC1021p0, NetworkStateManager networkStateManager) {
        return new RealTrackingEventsLogger(context, trackingEventsCache, c6249w, trackingMetadataProvider, c4468c, c11430e, str, interfaceC1021p0, networkStateManager);
    }

    public RealTrackingEventsLogger get(String str) {
        return newInstance(this.contextProvider.get(), this.cacheProvider.get(), this.moshiProvider.get(), this.metadataProvider.get(), this.sdkFilesManagerProvider.get(), this.featureFlagManagerProvider.get(), str, this.coroutineScopeProvider.get(), this.networkStateManagerProvider.get());
    }
}
