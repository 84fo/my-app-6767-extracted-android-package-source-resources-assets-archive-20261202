package com.withpersona.sdk2.inquiry.tracking.network;

import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_ProvideMoshiJsonAdapterBindingFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3408x6e2655ed implements InterfaceC12697d<Set<JsonAdapterBinding<?>>> {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_ProvideMoshiJsonAdapterBindingFactory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3408x6e2655ed INSTANCE = new C3408x6e2655ed();

        private InstanceHolder() {
        }
    }

    public static C3408x6e2655ed create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<JsonAdapterBinding<?>> provideMoshiJsonAdapterBinding() {
        return (Set) C12701h.m48415e(TrackingEventsServiceModule.provideMoshiJsonAdapterBinding());
    }

    @Override // yt.InterfaceC13406a
    public Set<JsonAdapterBinding<?>> get() {
        return provideMoshiJsonAdapterBinding();
    }
}
