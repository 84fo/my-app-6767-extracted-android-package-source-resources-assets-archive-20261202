package p137fq;

import android.content.Context;
import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p143g.AbstractC5477d;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;

/* JADX INFO: renamed from: fq.p0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C5387p0 implements InterfaceC12697d<C5384o0.a> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<Context> f21201a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<AbstractC5477d<String>> f21202b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<TrackingEventsLogger> f21203c;

    public C5387p0(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<AbstractC5477d<String>> interfaceC12702i2, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i3) {
        this.f21201a = interfaceC12702i;
        this.f21202b = interfaceC12702i2;
        this.f21203c = interfaceC12702i3;
    }

    /* JADX INFO: renamed from: a */
    public static C5387p0 m24720a(InterfaceC12702i<Context> interfaceC12702i, InterfaceC12702i<AbstractC5477d<String>> interfaceC12702i2, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i3) {
        return new C5387p0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3);
    }

    /* JADX INFO: renamed from: c */
    public static C5384o0.a m24721c(Context context, AbstractC5477d<String> abstractC5477d, TrackingEventsLogger trackingEventsLogger) {
        return new C5384o0.a(context, abstractC5477d, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5384o0.a get() {
        return m24721c(this.f21201a.get(), this.f21202b.get(), this.f21203c.get());
    }
}
