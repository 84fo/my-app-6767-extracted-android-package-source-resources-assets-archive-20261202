package iq;

import android.content.Context;
import androidx.p637lifecycle.C0703l0;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p019av.InterfaceC1021p0;
import p137fq.C5368j;
import p137fq.C5382n1;
import p137fq.C5384o0;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: iq.m */
/* JADX INFO: loaded from: classes3.dex */
public final class C6661m {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f25568a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C5384o0.a> f25569b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C5368j.a> f25570c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f25571d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12702i<InterfaceC1021p0> f25572e;

    public C6661m(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5384o0.a> interfaceC12702i2, InterfaceC12702i<C5368j.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i5) {
        this.f25568a = interfaceC12702i;
        this.f25569b = interfaceC12702i2;
        this.f25570c = interfaceC12702i3;
        this.f25571d = interfaceC12702i4;
        this.f25572e = interfaceC12702i5;
    }

    /* JADX INFO: renamed from: a */
    public static C6661m m28147a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5384o0.a> interfaceC12702i2, InterfaceC12702i<C5368j.a> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4, InterfaceC12702i<InterfaceC1021p0> interfaceC12702i5) {
        return new C6661m(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4, interfaceC12702i5);
    }

    /* JADX INFO: renamed from: c */
    public static C6660l m28148c(C5382n1.Props props, C0703l0 c0703l0, Context context, C5384o0.a aVar, C5368j.a aVar2, TrackingEventsLogger trackingEventsLogger, InterfaceC1021p0 interfaceC1021p0) {
        return new C6660l(props, c0703l0, context, aVar, aVar2, trackingEventsLogger, interfaceC1021p0);
    }

    /* JADX INFO: renamed from: b */
    public C6660l m28149b(C5382n1.Props props, C0703l0 c0703l0) {
        return m28148c(props, c0703l0, this.f25568a.get(), this.f25569b.get(), this.f25570c.get(), this.f25571d.get(), this.f25572e.get());
    }
}
