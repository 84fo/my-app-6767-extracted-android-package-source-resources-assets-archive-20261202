package p569xo;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11029h0;
import sn.C11056t;
import to.C11430e;

/* JADX INFO: renamed from: xo.a0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C12886a0 implements InterfaceC12697d<C12911z> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11029h0> f47292a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11056t> f47293b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<C11430e> f47294c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<TrackingEventsLogger> f47295d;

    public C12886a0(InterfaceC12702i<C11029h0> interfaceC12702i, InterfaceC12702i<C11056t> interfaceC12702i2, InterfaceC12702i<C11430e> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        this.f47292a = interfaceC12702i;
        this.f47293b = interfaceC12702i2;
        this.f47294c = interfaceC12702i3;
        this.f47295d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C12886a0 m49354a(InterfaceC12702i<C11029h0> interfaceC12702i, InterfaceC12702i<C11056t> interfaceC12702i2, InterfaceC12702i<C11430e> interfaceC12702i3, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i4) {
        return new C12886a0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C12911z m49355c(C11029h0 c11029h0, C11056t c11056t, C11430e c11430e, TrackingEventsLogger trackingEventsLogger) {
        return new C12911z(c11029h0, c11056t, c11430e, trackingEventsLogger);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C12911z get() {
        return m49355c(this.f47292a.get(), this.f47293b.get(), this.f47294c.get(), this.f47295d.get());
    }
}
