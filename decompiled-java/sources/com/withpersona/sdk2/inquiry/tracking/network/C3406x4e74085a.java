package com.withpersona.sdk2.inquiry.tracking.network;

import com.withpersona.sdk2.inquiry.network.core.JsonAdapterBinding;
import java.util.Set;
import p543wt.C12701h;
import p543wt.InterfaceC12697d;

/* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_Companion_ProvideMoshiJsonAdapterBindingFactory */
/* JADX INFO: loaded from: classes3.dex */
public final class C3406x4e74085a implements InterfaceC12697d<Set<JsonAdapterBinding<?>>> {

    /* JADX INFO: renamed from: com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsServiceModule_Companion_ProvideMoshiJsonAdapterBindingFactory$InstanceHolder */
    public static final class InstanceHolder {
        static final C3406x4e74085a INSTANCE = new C3406x4e74085a();

        private InstanceHolder() {
        }
    }

    public static C3406x4e74085a create() {
        return InstanceHolder.INSTANCE;
    }

    public static Set<JsonAdapterBinding<?>> provideMoshiJsonAdapterBinding() {
        return (Set) C12701h.m48415e(TrackingEventsServiceModule.INSTANCE.provideMoshiJsonAdapterBinding());
    }

    @Override // yt.InterfaceC13406a
    public Set<JsonAdapterBinding<?>> get() {
        return provideMoshiJsonAdapterBinding();
    }
}
