package mq;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p083dr.C3888c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: mq.g0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8221g0 implements InterfaceC12697d<C8213f0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C3888c> f30659a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<TrackingEventsLogger> f30660b;

    public C8221g0(InterfaceC12702i<C3888c> interfaceC12702i, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i2) {
        this.f30659a = interfaceC12702i;
        this.f30660b = interfaceC12702i2;
    }

    /* JADX INFO: renamed from: a */
    public static C8221g0 m33244a(InterfaceC12702i<C3888c> interfaceC12702i, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i2) {
        return new C8221g0(interfaceC12702i, interfaceC12702i2);
    }

    /* JADX INFO: renamed from: c */
    public static C8213f0 m33245c(C3888c c3888c, TrackingEventsLogger trackingEventsLogger) {
        return new C8213f0(c3888c, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8213f0 get() {
        return m33245c(this.f30659a.get(), this.f30660b.get());
    }
}
