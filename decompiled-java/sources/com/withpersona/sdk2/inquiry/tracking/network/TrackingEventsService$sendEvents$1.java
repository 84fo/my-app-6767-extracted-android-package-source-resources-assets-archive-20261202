package com.withpersona.sdk2.inquiry.tracking.network;

import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p140fu.C5447c;
import p634zt.C13946n;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
@InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.network.TrackingEventsService", m26366f = "TrackingEventsService.kt", m26367l = {38}, m26368m = "sendEvents-0E7RQCE$tracking_events_release")
public final class TrackingEventsService$sendEvents$1 extends AbstractC6007d {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TrackingEventsService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackingEventsService$sendEvents$1(TrackingEventsService trackingEventsService, InterfaceC4681b<? super TrackingEventsService$sendEvents$1> interfaceC4681b) {
        super(interfaceC4681b);
        this.this$0 = trackingEventsService;
    }

    @Override // gu.AbstractC6004a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM52839sendEvents0E7RQCE$tracking_events_release = this.this$0.m52839sendEvents0E7RQCE$tracking_events_release(null, null, this);
        return objM52839sendEvents0E7RQCE$tracking_events_release == C5447c.m24843e() ? objM52839sendEvents0E7RQCE$tracking_events_release : C13946n.m52690a(objM52839sendEvents0E7RQCE$tracking_events_release);
    }
}
