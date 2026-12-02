package p314nq;

import com.withpersona.sdk2.inquiry.tracking.TrackingEventsLogger;
import p543wt.C12696c;
import p543wt.InterfaceC12697d;
import p543wt.InterfaceC12702i;
import sn.C11012b1;
import sn.C11056t;
import to.C11430e;
import tt.InterfaceC11562a;

/* JADX INFO: renamed from: nq.q0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9006q0 implements InterfaceC12697d<C9004p0> {

    /* JADX INFO: renamed from: a */
    public final InterfaceC12702i<C11056t> f34400a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC12702i<C11012b1> f34401b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC12702i<TrackingEventsLogger> f34402c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC12702i<C11430e> f34403d;

    public C9006q0(InterfaceC12702i<C11056t> interfaceC12702i, InterfaceC12702i<C11012b1> interfaceC12702i2, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i3, InterfaceC12702i<C11430e> interfaceC12702i4) {
        this.f34400a = interfaceC12702i;
        this.f34401b = interfaceC12702i2;
        this.f34402c = interfaceC12702i3;
        this.f34403d = interfaceC12702i4;
    }

    /* JADX INFO: renamed from: a */
    public static C9006q0 m36885a(InterfaceC12702i<C11056t> interfaceC12702i, InterfaceC12702i<C11012b1> interfaceC12702i2, InterfaceC12702i<TrackingEventsLogger> interfaceC12702i3, InterfaceC12702i<C11430e> interfaceC12702i4) {
        return new C9006q0(interfaceC12702i, interfaceC12702i2, interfaceC12702i3, interfaceC12702i4);
    }

    /* JADX INFO: renamed from: c */
    public static C9004p0 m36886c(C11056t c11056t, InterfaceC11562a<C11012b1> interfaceC11562a, TrackingEventsLogger trackingEventsLogger, C11430e c11430e) {
        return new C9004p0(c11056t, interfaceC11562a, trackingEventsLogger, c11430e);
    }

    @Override // yt.InterfaceC13406a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C9004p0 get() {
        return m36886c(this.f34400a.get(), C12696c.m48399b(this.f34401b), this.f34402c.get(), this.f34403d.get());
    }
}
