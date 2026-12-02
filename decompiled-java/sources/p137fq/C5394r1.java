package p137fq;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: fq.r1 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5394r1 implements InterfaceC12697d<C5382n1> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f21214a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C5384o0.a> f21215b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C5401u> f21216c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f21217d;

    public C5394r1(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5384o0.a> interfaceC12702i2, InterfaceC12702i<C5401u> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        this.f21214a = interfaceC12702i;
        this.f21215b = interfaceC12702i2;
        this.f21216c = interfaceC12702i3;
        this.f21217d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C5394r1 m24723a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<C5384o0.a> interfaceC12702i2, InterfaceC12702i<C5401u> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        return new C5394r1(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C5382n1 m24724c(Context context, C5384o0.a aVar, C5401u c5401u, TrackingEventsLogger trackingEventsLogger) {
        return new C5382n1(context, aVar, c5401u, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5382n1 get() {
        return m24724c(this.f21214a.get(), this.f21215b.get(), this.f21216c.get(), this.f21217d.get());
    }
}
