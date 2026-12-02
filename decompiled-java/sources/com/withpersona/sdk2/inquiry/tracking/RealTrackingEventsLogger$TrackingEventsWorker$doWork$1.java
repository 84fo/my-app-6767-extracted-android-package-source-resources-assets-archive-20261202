package com.withpersona.sdk2.inquiry.tracking;

import eu.InterfaceC4681b;
import gu.AbstractC6007d;
import gu.InterfaceC6009f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p638kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m29993k = 3, m29994mv = {2, 2, 0}, m29996xi = 48)
@InterfaceC6009f(m26365c = "com.withpersona.sdk2.inquiry.tracking.RealTrackingEventsLogger$TrackingEventsWorker", m26366f = "RealTrackingEventsLogger.kt", m26367l = {218, 218, 218, 218, 218, 218, 191, 218, 218, 218}, m26368m = "doWork")
public final class RealTrackingEventsLogger$TrackingEventsWorker$doWork$1 extends AbstractC6007d {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RealTrackingEventsLogger.TrackingEventsWorker this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealTrackingEventsLogger$TrackingEventsWorker$doWork$1(RealTrackingEventsLogger.TrackingEventsWorker trackingEventsWorker, InterfaceC4681b<? super RealTrackingEventsLogger$TrackingEventsWorker$doWork$1> interfaceC4681b) {
        super(interfaceC4681b);
        this.this$0 = trackingEventsWorker;
    }

    @Override // gu.AbstractC6004a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.doWork(this);
    }
}
